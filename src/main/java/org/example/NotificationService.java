package org.example;

import org.example.Repositories.IdempotencyRepository;
import org.example.enums.NotificationChannelType;

import java.util.List;

public class NotificationService {
    private NotificationTemplateService notificationTemplateService;
    private IdempotencyRepository idempotencyRepository;
    private NotificationChannelFactory factory;

    public NotificationService(NotificationTemplateService notificationTemplateService, IdempotencyRepository idempotencyRepository, NotificationChannelFactory factory) {
        this.notificationTemplateService = notificationTemplateService;
        this.factory = factory;
        this.idempotencyRepository = idempotencyRepository;
    }


    public void sendNotification(NotificationRequest notificationRequest) {
        //Check duplicate notification request
        if (!idempotencyRepository.saveNotificationRequest(notificationRequest)) {
            System.out.println("Notification Request already exists");
            return;
        }


        //Create Notification
        Notification newNotification = notificationTemplateService.createNotification(notificationRequest);
        idempotencyRepository.saveNotificationRequest(notificationRequest);

        //Fan-out Notification request
        List<NotificationChannelType> userPreference = notificationRequest.user.getUserPreference();
        for(NotificationChannelType channelType : userPreference) {
            System.out.println("Processing channel: " + channelType);
            NotificationChannel notificationChannel = factory.getNotificationChannel(channelType);
            System.out.println("Channel :"+notificationChannel);
            notificationChannel.send(newNotification);
        }
    }
}
