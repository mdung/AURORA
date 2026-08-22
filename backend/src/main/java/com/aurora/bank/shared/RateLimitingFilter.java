package com.aurora.bank.shared;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.time.Duration;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@Component
public class RateLimitingFilter extends OncePerRequestFilter {

    private static final int MAX_REQUESTS_PER_MINUTE = 100;
    private final Map<String, AtomicInteger> requestCounts = new ConcurrentHashMap<>();
    private final Map<String, Long> windowStartTimes = new ConcurrentHashMap<>();

    @Autowired(required = false)
    private StringRedisTemplate redisTemplate;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        String clientIp = request.getRemoteAddr();
        String redisKey = "rate_limit:" + clientIp;

        boolean allowed = true;

        if (redisTemplate != null) {
            try {
                Long currentCount = redisTemplate.opsForValue().increment(redisKey);
                if (currentCount != null && currentCount == 1) {
                    redisTemplate.expire(redisKey, Duration.ofMinutes(1));
                }
                if (currentCount != null && currentCount > MAX_REQUESTS_PER_MINUTE) {
                    allowed = false;
                }
            } catch (Exception e) {
                // Redis unreachable fallback to in-memory map
                allowed = checkInMemoryLimit(clientIp);
            }
        } else {
            allowed = checkInMemoryLimit(clientIp);
        }

        if (!allowed) {
            response.setStatus(HttpStatus.TOO_MANY_REQUESTS.value());
            response.setContentType("application/json");
            response.getWriter().write("{\"error\":\"429 Too Many Requests\",\"message\":\"Rate limit exceeded. Maximum 100 requests per minute allowed.\"}");
            return;
        }

        filterChain.doFilter(request, response);
    }

    private boolean checkInMemoryLimit(String clientIp) {
        long now = System.currentTimeMillis();
        windowStartTimes.putIfAbsent(clientIp, now);
        long windowStart = windowStartTimes.get(clientIp);

        if (now - windowStart > 60000) {
            windowStartTimes.put(clientIp, now);
            requestCounts.put(clientIp, new AtomicInteger(0));
        }

        AtomicInteger count = requestCounts.computeIfAbsent(clientIp, k -> new AtomicInteger(0));
        return count.incrementAndGet() <= MAX_REQUESTS_PER_MINUTE;
    }
}
