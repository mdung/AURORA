package com.aurora.bank.notification;

import com.aurora.bank.identity.User;
import com.aurora.bank.shared.ApiResponse;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/notifications")
public class NotificationController {

    private final NotificationService notificationService;
    private final NotificationRepository notificationRepository;

    public NotificationController(NotificationService notificationService, NotificationRepository notificationRepository) {
        this.notificationService = notificationService;
        this.notificationRepository = notificationRepository;
    }

    @GetMapping
    public ApiResponse<List<Notification>> getNotifications(@AuthenticationPrincipal User user) {
        return ApiResponse.ok(notificationService.getUserNotifications(user.getId()));
    }

    @GetMapping("/unread-count")
    public ApiResponse<Long> getUnreadCount(@AuthenticationPrincipal User user) {
        return ApiResponse.ok(notificationRepository.countByUserIdAndReadStatusFalse(user.getId()));
    }

    @PostMapping("/{id}/read")
    public ApiResponse<String> markAsRead(@PathVariable Long id) {
        notificationService.markAsRead(id);
        return ApiResponse.ok("Marked notification as read", "SUCCESS");
    }
}
