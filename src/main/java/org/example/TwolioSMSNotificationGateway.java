package org.example;

public class TwolioSMSNotificationGateway implements SMSNotificationGateway{
    @Override
    public void submit(Notification notification) {
        System.out.println("SMS sent on user mobile number :"+notification.getMessage());
    }
}
