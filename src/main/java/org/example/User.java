package org.example;

import org.example.enums.NotificationChannelType;

import java.util.List;

public class User {
    public String userId;
    public String userName;
    public String userEmail;
    public String userPhoneNumber;
    public List<NotificationChannelType> userPreference;

    public User(String userId, String userName, String userEmail, String userPhoneNumber, List<NotificationChannelType> userPreference) {
        this.userEmail = userEmail;
        this.userName = userName;
        this.userId = userId;
        this.userPhoneNumber = userPhoneNumber;
        this.userPreference = userPreference;
    }

    public String getUserEmailById(String userId) {
        return userEmail;
    }

    public String getUserPhoneNumberById(String userId) {
        return userPhoneNumber;
    }

    public List<NotificationChannelType> getUserPreference() {
        return userPreference;
    }

}
