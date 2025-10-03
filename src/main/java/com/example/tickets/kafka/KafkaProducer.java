package com.example.tickets.kafka;

import com.example.tickets.service.dto.SupportTicketDTO;
import org.apache.logging.log4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducer {

    private static final org.slf4j.Logger logger = LoggerFactory.getLogger(KafkaProducer.class);

    private KafkaTemplate<String, TicketEvent> kafkaTemplate;

    public KafkaProducer(KafkaTemplate<String, TicketEvent> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendMessage(TicketEvent ticketEvent){
        logger.info(String.format("Message sent: " + ticketEvent.getTicketId()));
        kafkaTemplate.send("ticket-events", ticketEvent);
    }
}
