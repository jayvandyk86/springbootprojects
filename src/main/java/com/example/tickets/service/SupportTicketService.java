package com.example.tickets.service;

import com.example.tickets.domain.SupportTicket;
import com.example.tickets.service.dto.SupportTicketDTO;

public interface SupportTicketService {

    SupportTicket save(SupportTicketDTO supportTicketDTO);

    SupportTicketDTO findOne(long id);
}
