package com.example.tickets.repository;

import com.example.tickets.domain.SupportTicket;
import com.example.tickets.service.dto.SupportTicketDTO;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SupportTicketRepository extends CrudRepository<SupportTicket, Long> {

    SupportTicket save(SupportTicket ticket);

    Optional<SupportTicket> findById(long Id);
}
