package com.LLD.NotificationSystem.Strategy;

import com.LLD.NotificationSystem.enums.ChannelType;
import org.springframework.stereotype.Component;

@Component
public class EmailNotificationSystem implements SendNotification{
    @Override
    public ChannelType getChannelType() {
        return ChannelType.EMAIL;
    }

    @Override
    public void sendNotification(String message) {
        System.out.println("Email Notification System");
    }
}
