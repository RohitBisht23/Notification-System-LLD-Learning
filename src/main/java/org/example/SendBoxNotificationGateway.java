package org.example;

public class SendBoxNotificationGateway implements EmailNotificationGateway{
    @Override
    public void submit(Notification notification) {
        System.out.println("Notification send Via Email :"+notification.getMessage());
    }
}
