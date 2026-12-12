package com.NIT.LabTask12.manager;

import com.NIT.LabTask12.service.NotificationService;
import com.NIT.LabTask12.validation.BeanValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class NotificationManager {

    private NotificationService notificationService;

    @Autowired
    @Qualifier("smsNotification")
    public void setNotificationService(NotificationService notificationService) {
        this.notificationService = BeanValidator.requireNonNull(notificationService, "notificationService");
    }

    public String notifyUser() {
        return BeanValidator.requireNonNull(notificationService, "notificationService").sendNotification();
    }
}
