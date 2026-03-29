package com.LLD.NotificationSystem.service;

import com.LLD.NotificationSystem.enums.ChannelType;
import com.LLD.NotificationSystem.factory.NotificationFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NotificationService {
     private final NotificationFactory notificationFactory;

     public void send(ChannelType type,String message) {
         notificationFactory.getNotification(type);
     }


}
