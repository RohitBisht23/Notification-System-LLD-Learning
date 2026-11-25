package org.example;

import org.example.Repositories.NotificationTemplateRepository;

import java.util.Map;
import java.util.UUID;

public class NotificationTemplateService {
    private NotificationTemplateRepository notificationTemplateRepository;

    public NotificationTemplateService(NotificationTemplateRepository notificationTemplateRepository) {
        this.notificationTemplateRepository = notificationTemplateRepository;
    }

    public Notification createNotification(NotificationRequest notificationRequest) {
        NotificationTemplate notificationTemplate = notificationTemplateRepository.getNotificationTemplateByTemplateId(notificationRequest.templateId);

        String message = notificationTemplate.getBody();

        for(Map.Entry<String, String> entry : notificationRequest.templateData.entrySet()) {
            message =  message.replace(
                    "{{"+entry.getKey()+"}}",
                    entry.getValue()
            );
        }

        return new Notification(
                UUID.randomUUID(),
                notificationRequest.user.userId,
                notificationTemplate.getSubject(),
                message
        );
    }
}
