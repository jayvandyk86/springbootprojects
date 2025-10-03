package com.example.tickets.service.impl;

import com.example.tickets.domain.SupportTicket;
import com.example.tickets.repository.SupportTicketRepository;
import com.example.tickets.service.SupportTicketService;
import com.example.tickets.service.dto.SupportTicketDTO;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.util.Optional;

@Service
public class SupportTicketServiceImpl implements SupportTicketService {


    private final SupportTicketRepository repository;

    public SupportTicketServiceImpl(SupportTicketRepository repository) {
        this.repository = repository;
    }

    @Override
    public SupportTicket save(SupportTicketDTO supportTicketDTO) {

        SupportTicket ticket = new SupportTicket();

        ticket.setTitle(supportTicketDTO.title());
        ticket.setDescription(supportTicketDTO.description());
        ticket.setStatus(supportTicketDTO.status());
        ticket.setCreatedAt(supportTicketDTO.createdAt());
        ticket.setUpdatedAt(supportTicketDTO.updatedAt());

        SupportTicket resultTicket = repository.save(ticket);

        return resultTicket;
    }

    @Override
    public SupportTicketDTO findOne(long id) {
        Optional<SupportTicket> ticket = repository.findById(id);

        if(ticket.isPresent()){
            return new SupportTicketDTO(
                    ticket.get().getId(),ticket.get().getTitle(), ticket.get().getDescription(), ticket.get().getStatus(),
                    ticket.get().getCreatedAt(), ticket.get().getUpdatedAt());
        }

        return null;
    }
}
