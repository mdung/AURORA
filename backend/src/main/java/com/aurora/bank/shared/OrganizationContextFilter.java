package com.aurora.bank.shared;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class OrganizationContextFilter extends OncePerRequestFilter {

    public static final String HEADER_LEGAL_ENTITY_ID = "X-Legal-Entity-Id";
    private static final ThreadLocal<Long> CURRENT_LEGAL_ENTITY = new ThreadLocal<>();

    public static Long getCurrentLegalEntityId() {
        return CURRENT_LEGAL_ENTITY.get();
    }

    public static void setCurrentLegalEntityId(Long legalEntityId) {
        CURRENT_LEGAL_ENTITY.set(legalEntityId);
    }

    public static void clear() {
        CURRENT_LEGAL_ENTITY.remove();
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {
        String entityHeader = request.getHeader(HEADER_LEGAL_ENTITY_ID);
        if (entityHeader != null && !entityHeader.isBlank()) {
            try {
                Long entityId = Long.parseLong(entityHeader);
                setCurrentLegalEntityId(entityId);
            } catch (NumberFormatException ignored) {}
        }
        try {
            filterChain.doFilter(request, response);
        } finally {
            clear();
        }
    }
}
