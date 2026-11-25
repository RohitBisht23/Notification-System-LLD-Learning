package org.example;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class EmailNotificationChannel implements NotificationChannel{
    private EmailNotificationGateway emailNotificationGateway;

    ExecutorService threadPool = Executors.newFixedThreadPool(5);

    public void setEmailNotificationGateway(EmailNotificationGateway emailNotificationGateway) {
        this.emailNotificationGateway = emailNotificationGateway;
    }
    @Override
    public void send(Notification notification) {
        threadPool.submit(() ->{
            emailNotificationGateway.submit(notification);
        });
    }
}
