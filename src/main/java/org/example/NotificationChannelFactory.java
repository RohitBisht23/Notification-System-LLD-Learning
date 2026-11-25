package org.example;

import org.example.enums.NotificationChannelType;

import java.util.HashMap;
import java.util.Map;


public class NotificationChannelFactory {

    private Map<NotificationChannelType, NotificationChannel>
            notificationChannelTypeNotificationChannelMap = new HashMap<>();

    public NotificationChannel getNotificationChannel(
            NotificationChannelType channelType) {

        NotificationChannel notificationChannel = null;

        switch (channelType) {

            case SMS:
                if (notificationChannelTypeNotificationChannelMap.containsKey(channelType)) {
                    return notificationChannelTypeNotificationChannelMap.get(channelType);
                }

                SMSNotificationChannel smsChannel = new SMSNotificationChannel();

                // Inject gateway using setter
                smsChannel.setSmsNotificationGateway(
                        new TwolioSMSNotificationGateway()
                );

                notificationChannel = smsChannel;

                notificationChannelTypeNotificationChannelMap.put(
                        channelType, notificationChannel
                );
                break;

            case EMAIL:
                if (notificationChannelTypeNotificationChannelMap.containsKey(channelType)) {
                    return notificationChannelTypeNotificationChannelMap.get(channelType);
                }

                EmailNotificationChannel emailChannel = new EmailNotificationChannel();

                // Inject gateway using setter
                emailChannel.setEmailNotificationGateway(
                        new SendBoxNotificationGateway()
                );

                notificationChannel = emailChannel;

                notificationChannelTypeNotificationChannelMap.put(
                        channelType, notificationChannel
                );
                break;

            default:
                throw new IllegalArgumentException(
                        "No notification channel exists: " + channelType
                );
        }

        return notificationChannel;
    }
}
