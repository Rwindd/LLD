package com.LLD.NotificationSystem.Strategy;

import com.LLD.NotificationSystem.enums.ChannelType;

public interface SendNotification {
    ChannelType getChannelType();
    void sendNotification(String message);
}
