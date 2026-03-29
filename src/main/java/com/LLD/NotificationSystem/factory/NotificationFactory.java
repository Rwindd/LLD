package com.LLD.NotificationSystem.factory;

import com.LLD.NotificationSystem.Strategy.SendNotification;
import com.LLD.NotificationSystem.enums.ChannelType;
import lombok.extern.apachecommons.CommonsLog;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class NotificationFactory {
       Map<ChannelType, SendNotification> notifications;

       public NotificationFactory(List<SendNotification> notify) {
            this.notifications = new HashMap<>();

            for(SendNotification i : notify){
                notifications.put(i.getChannelType(),i);
            }
       }
       public SendNotification getNotification(ChannelType channelType){
           SendNotification i = notifications.get(channelType);
           return i;
       }
}
