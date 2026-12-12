package com.NIT.LabTask12.service;

public class EmailNotification implements NotificationService {

    @Override
    public String sendNotification() {
        return "Notification sent using Email Notification";
    }
}
