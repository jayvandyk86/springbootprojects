package com.example.tickets.service.dto;

import com.example.tickets.domain.Status;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

public record SupportTicketDTO(Long id, String title, String description, Status status, LocalDateTime createdAt, LocalDateTime updatedAt) {

}
