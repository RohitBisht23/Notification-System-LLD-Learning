package org.example.Repositories;

import org.example.Notification;
import org.example.NotificationRequest;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class IdempotencyRepository {
    private final Map<String, NotificationRequest> notificationIdempotencyRepository = new ConcurrentHashMap<>();

    public boolean saveNotificationRequest(NotificationRequest request) {
        return notificationIdempotencyRepository.putIfAbsent(
                request.idempotencyKey,
                request
        ) == null;
    }

}
