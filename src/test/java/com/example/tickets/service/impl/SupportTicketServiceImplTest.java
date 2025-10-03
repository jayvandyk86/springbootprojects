package com.example.tickets.service.impl;

import com.example.tickets.domain.Status;
import com.example.tickets.domain.SupportTicket;
import com.example.tickets.repository.SupportTicketRepository;
import com.example.tickets.service.dto.SupportTicketDTO;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@SpringBootTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.ANY)
class SupportTicketServiceImplTest {

    @MockitoBean
    private SupportTicketServiceImpl service;

    @Mock
    private SupportTicketRepository repository;

    @BeforeEach
    void setUp() {
    }

    @AfterEach
    void tearDown() {
    }

    @Test
    void testSave() {

        SupportTicket expectedTicket = new SupportTicket();
        expectedTicket.setId(1);
        expectedTicket.setTitle("Wrong URL");
        expectedTicket.setDescription("Received wrong url");
        expectedTicket.setStatus(Status.OPEN);
        expectedTicket.setCreatedAt(LocalDateTime.now());
        expectedTicket.setUpdatedAt(LocalDateTime.now());

        //when(repository.save(expectedTicket)).thenReturn(expectedTicket);

        SupportTicket resultTicket = service.save(new SupportTicketDTO((long)  2, "Wrong URL", "Received wrong url",
                Status.OPEN, LocalDateTime.now(), LocalDateTime.now()));

        Optional<SupportTicket> createdTicket = repository.findById(1L);

        assertNotNull(createdTicket);

    }

    @Test
    void TestFindOne() {

        SupportTicket resultTicket = service.save(new SupportTicketDTO((long)  1, "Wrong URL", "Received wrong url",
                Status.OPEN, LocalDateTime.now(), LocalDateTime.now()));

        Optional<SupportTicket> createdTicket = repository.findById(1L);

        assertNotNull(createdTicket);

    }
}