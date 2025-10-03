package com.example.tickets.kafka;

import com.example.tickets.service.dto.SupportTicketDTO;

import java.time.LocalDateTime;

public class TicketEvent {

    private EventType eventType;

    private long ticketId;

    private LocalDateTime timeStamp;

    private SupportTicketDTO payload;

    public TicketEvent(long ticketId, EventType eventType, LocalDateTime timeStamp, SupportTicketDTO payload) {
        this.eventType = eventType;
        this.ticketId = ticketId;
        this.timeStamp = timeStamp;
        this.payload = payload;
    }

    public EventType getEventType() {
        return eventType;
    }

    public void setEventType(EventType eventType) {
        this.eventType = eventType;
    }

    public long getTicketId() {
        return ticketId;
    }

    public void setTicketId(long ticketId) {
        this.ticketId = ticketId;
    }

    public LocalDateTime getTimeStamp() {
        return timeStamp;
    }

    public void setTimeStamp(LocalDateTime timeStamp) {
        this.timeStamp = timeStamp;
    }

    public SupportTicketDTO getPayload() {
        return payload;
    }

    public void setPayload(SupportTicketDTO payload) {
        this.payload = payload;
    }
}
