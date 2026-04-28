package com.actuallyhere.presence.consumers;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class KafkaPresenceConsumer {

    @KafkaListener(topics = "presence-topic", groupId = "presence-group")
    public void consume(String message) {
        System.out.println("Received presence message: " + message);
    }
}
