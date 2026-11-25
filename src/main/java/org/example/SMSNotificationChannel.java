package org.example;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class SMSNotificationChannel implements NotificationChannel{

    private SMSNotificationGateway smsNotificationGateway;
    ExecutorService threadPool = Executors.newFixedThreadPool(5);
    public void setSmsNotificationGateway(SMSNotificationGateway smsNotificationGateway) {
        this.smsNotificationGateway = smsNotificationGateway;
    }
    

    @Override
    public void send(Notification notification) {
        threadPool.submit(() -> {
            smsNotificationGateway.submit(notification);
        });
    }
}
