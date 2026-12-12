package com.NIT.LabTask12.service;

public class SmsNotification implements NotificationService {

    @Override
    public String sendNotification() {
        return "Notification sent using SMS Notification";
    }
}
