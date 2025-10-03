package com.example.tickets.controller;

import com.example.tickets.domain.Status;
import com.example.tickets.domain.SupportTicket;
import com.example.tickets.service.SupportTicketService;
import com.example.tickets.service.dto.SupportTicketDTO;
import com.example.tickets.service.impl.SupportTicketServiceImpl;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

import static com.fasterxml.jackson.databind.type.LogicalType.DateTime;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import com.fasterxml.jackson.databind.ObjectMapper;

@SpringBootTest
@AutoConfigureMockMvc
class SupportTicketControllerTest {

    @Autowired
    MockMvc mockMvc;

    @MockitoBean
    private SupportTicketServiceImpl service;

    @Test
    void createTicket() throws Exception {

        SupportTicket resultTicket = new SupportTicket();
        resultTicket.setId(1);
        resultTicket.setTitle("Wrong URL");
        resultTicket.setDescription("Received wrong url");
        resultTicket.setStatus(Status.OPEN);
        resultTicket.setCreatedAt(LocalDateTime.now());
        resultTicket.setUpdatedAt(LocalDateTime.now());

        SupportTicketDTO ticketToCreate = new SupportTicketDTO(1L, "Wrong URL", "Received wrong url",
                Status.OPEN, LocalDateTime.now() , LocalDateTime.now());

        String asJsonText = """
                {
                    "id": 1,
                    "title": "Wrong URL",
                    "description": "Wrong url",
                    "status": "OPEN",
                    "CreatedAt": "2025-10-01T10:00:00Z",
                    "UpdatedAt": "2025-10-01T10:00:00Z"
                }
                """;

        when(service.save(ticketToCreate)).thenReturn(resultTicket);

        mockMvc.perform(post("/tickets")
                .content(asJsonText)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isCreated());
    }

    @Test
    void getTicket() throws Exception {

        when(service.findOne(1)).thenReturn(new SupportTicketDTO((long) 1, "Wrong URL", "Received wrong url",
                Status.OPEN, LocalDateTime.now(), LocalDateTime.now()));

        mockMvc.perform(get("/tickets/{id}", 1)
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());

    }

    public static String asJsonString(final Object obj) {
        try {
            return new ObjectMapper().writeValueAsString(obj);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}