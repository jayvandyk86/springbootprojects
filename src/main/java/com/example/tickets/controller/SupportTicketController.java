package com.example.tickets.controller;

import com.example.tickets.domain.SupportTicket;
import com.example.tickets.kafka.EventType;
import com.example.tickets.kafka.KafkaProducer;
import com.example.tickets.kafka.TicketEvent;
import com.example.tickets.repository.SupportTicketRepository;
import com.example.tickets.service.SupportTicketService;
import com.example.tickets.service.dto.SupportTicketDTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
public class SupportTicketController {

    private final SupportTicketRepository repository;

    private KafkaProducer kafkaProducer;

    @Autowired
    private final SupportTicketService service;

    SupportTicketController(SupportTicketService service, SupportTicketRepository repository, KafkaProducer kafkaProducer){
        this.service = service;
        this.repository = repository;
        this.kafkaProducer = kafkaProducer;
    }

    @PostMapping("/tickets")
    public ResponseEntity<SupportTicket> createTicket(@RequestBody SupportTicketDTO supportTicketDTO){

        SupportTicket result = service.save(supportTicketDTO);

        kafkaProducer.sendMessage(new TicketEvent(result.getId(), EventType.CREATED, LocalDateTime.now(), supportTicketDTO));
        return new ResponseEntity<>(result, HttpStatus.CREATED);
    }

    @GetMapping("/tickets/{id}")
    public SupportTicketDTO getTicket(@PathVariable Long id){

        SupportTicketDTO ticketDTO = service.findOne(id);
        return ticketDTO;
    }

    public static String asJsonString(final Object obj) {
        try {
            return new ObjectMapper().writeValueAsString(obj);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
