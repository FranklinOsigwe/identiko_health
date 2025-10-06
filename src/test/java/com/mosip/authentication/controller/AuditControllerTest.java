package com.mosip.authentication.controller;


import com.mosip.authentication.entity.AuditEvent;
import com.mosip.authentication.service.ServiceImpl;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.Instant;
import java.util.UUID;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;

@WebMvcTest(AuditController.class)
class AuditControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ServiceImpl auditService;

    @Test
    void shouldLogAuditEvent() throws Exception {
        AuditEvent event = AuditEvent.builder()
                .eventId(UUID.randomUUID())
                .eventType("LOGIN")
                .description("User attempted login")
                .userId("12345")
                .timestamp(Instant.now())
                .build();

        Mockito.when(auditService.logEvent(Mockito.any())).thenReturn(event);

        String json = """
            {
              "eventType": "LOGIN",
              "description": "User attempted login",
              "userId": "12345"
            }
        """;

        mockMvc.perform(post("/api/v1/audit/log")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("SUCCESS"));
    }
}

