package com.LLD.NotificationSystem.Strategy;

import com.LLD.NotificationSystem.enums.ChannelType;
import org.springframework.stereotype.Component;

@Component
public class PushNotificationSystem implements SendNotification{
    @Override
    public ChannelType getChannelType() {
        return ChannelType.PUSH;
    }

    @Override
    public void sendNotification(String message) {
        System.out.println("Push Notification System");
    }
}
