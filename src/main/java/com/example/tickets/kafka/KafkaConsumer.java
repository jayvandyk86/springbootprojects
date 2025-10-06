package com.example.tickets.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumer {

    @KafkaListener(topics = "ticket-events", groupId = "ticketsGroup")
    public void listen(String message){
        System.out.println(message);
    }
}
