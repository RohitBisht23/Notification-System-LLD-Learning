package org.example;

import java.util.Map;

public class NotificationRequest {
    public String notificationRequestId;
    public String idempotencyKey;
    public String templateId;
    public User user;
    public Map<String, String> templateData;

    public NotificationRequest(String notificationRequestId, String idempotencyKey, String templateId, User user, Map<String, String> templateData) {
        this.idempotencyKey = idempotencyKey;
        this.user = user;
        this.templateId =templateId;
        this.templateData = templateData;
        this.templateId = templateId;
        this.notificationRequestId = notificationRequestId;
    }

}
