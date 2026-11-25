package org.example.Repositories;

import org.example.NotificationTemplate;

import java.util.HashMap;
import java.util.Map;

public class NotificationTemplateRepository {
    Map<String, NotificationTemplate> notificationTemplateMap = new HashMap<>();
    public NotificationTemplate getNotificationTemplateByTemplateId(String templateId) {
        if(notificationTemplateMap.containsKey(templateId)) {
            return notificationTemplateMap.get(templateId);
        }
        return null;
    }

    public void saveTemplate(NotificationTemplate notificationTemplate) {
        notificationTemplateMap.put(notificationTemplate.getTemplateId(), notificationTemplate);
    }
}
