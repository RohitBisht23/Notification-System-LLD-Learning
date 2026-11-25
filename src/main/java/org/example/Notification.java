package org.example;

import java.util.UUID;

public class Notification {
    private UUID id;
    private String userId;
    private String subject;
    private String message;

    public Notification(UUID id, String userId, String subject, String message) {
        this.userId = userId;
        this.id = id;
        this.subject = subject;
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
