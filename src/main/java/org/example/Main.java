package org.example;

import org.example.Repositories.IdempotencyRepository;
import org.example.Repositories.NotificationTemplateRepository;
import org.example.enums.NotificationChannelType;

import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
// 1. Create repositories
        IdempotencyRepository idempotencyRepository =
                new IdempotencyRepository();

        NotificationTemplateRepository templateRepository =
                new NotificationTemplateRepository();

        // 2. Add notification template
        NotificationTemplate template = new NotificationTemplate(
                "WELCOME",
                "Welcome!",
                "Hello {{name}}, welcome to our platform!"
        );

        templateRepository.saveTemplate(template);

        // 3. Create template service
        NotificationTemplateService templateService =
                new NotificationTemplateService(templateRepository);

        // 4. Create external gateways
        SMSNotificationGateway smsGateway =
                new TwolioSMSNotificationGateway();

        EmailNotificationGateway emailGateway =
                new SendBoxNotificationGateway();

        // 5. Create notification channels and inject gateways
        SMSNotificationChannel smsChannel =
                new SMSNotificationChannel();
        smsChannel.setSmsNotificationGateway(smsGateway);

        EmailNotificationChannel emailChannel =
                new EmailNotificationChannel();
        emailChannel.setEmailNotificationGateway(emailGateway);

        // 6. Create factory and inject channels
        NotificationChannelFactory channelFactory = new NotificationChannelFactory();

        // 7. Create NotificationService
        NotificationService notificationService =
                new NotificationService(
                        templateService,
                        idempotencyRepository,
                        channelFactory
                );

        // 8. Create user
        User user = new User(
                "U101",
                "Rohit",
                "rohit@gmail.com",
                "9876543210",
                List.of(
                        NotificationChannelType.SMS,
                        NotificationChannelType.EMAIL
                )
        );

        // 9. Create notification request
        NotificationRequest request = new NotificationRequest(
                "REQ101",
                "IDEMP101",
                "WELCOME",
                user,
                Map.of("name", "Rohit")
        );

        // 10. Submit notification
        notificationService.sendNotification(request);

    }
}