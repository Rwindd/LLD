package com.LLD.NotificationSystem.Strategy;

import com.LLD.NotificationSystem.enums.ChannelType;
import org.springframework.stereotype.Component;


@Component
public class SMSNotificationSystem implements SendNotification{
    @Override
    public ChannelType getChannelType() {
        return ChannelType.SMS;
    }

    @Override
    public void sendNotification(String message) {
        System.out.println("SMS Notification System");
    }
}
