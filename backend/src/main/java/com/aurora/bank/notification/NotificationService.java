package com.aurora.bank.notification;

import com.aurora.bank.identity.User;
import com.aurora.bank.identity.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotificationService {

    private final NotificationRepository notificationRepository;
    private final BrevoEmailService emailService;
    private final UserRepository userRepository;

    public NotificationService(
            NotificationRepository notificationRepository,
            BrevoEmailService emailService,
            UserRepository userRepository
    ) {
        this.notificationRepository = notificationRepository;
        this.emailService = emailService;
        this.userRepository = userRepository;
    }

    public Notification notifyUser(Long userId, String title, String message, String category, String actionUrl) {
        Notification notification = new Notification(userId, title, message, category, actionUrl);
        Notification saved = notificationRepository.save(notification);

        userRepository.findById(userId).ifPresent(user -> {
            emailService.sendEmail(user.getEmail(), user.getFullName(), "AURORA Alert: " + title, "<p>" + message + "</p>");
        });

        return saved;
    }

    public List<Notification> getUserNotifications(Long userId) {
        return notificationRepository.findByUserIdOrderByCreatedAtDesc(userId);
    }

    public void markAsRead(Long notificationId) {
        notificationRepository.findById(notificationId).ifPresent(n -> {
            n.setReadStatus(true);
            notificationRepository.save(n);
        });
    }
}
