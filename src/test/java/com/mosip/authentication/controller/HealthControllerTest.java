package com.mosip.authentication.controller;

import com.mosip.authentication.dto.HealthResponseDto;
import com.mosip.authentication.service.ServiceImpl;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.mockito.Mockito.when;

@WebMvcTest(HealthController.class)
class HealthControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ServiceImpl serviceImpl;

    @Test
    void shouldReturnHealthDetails() throws Exception {
        // Arrange: Prepare mock response
        HealthResponseDto healthResponse = new HealthResponseDto("UP", LocalDateTime.now(), new HealthResponseDto.MetaData());

        when(serviceImpl.getHealthDetails())
                .thenReturn(ResponseEntity.ok(healthResponse));

        // Act & Assert
        mockMvc.perform(get("/api/v1/health/details")
                        .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("UP"))
                .andExpect(jsonPath("$.message").value("Service is running smoothly"));

        // Verify interaction
        Mockito.verify(serviceImpl).getHealthDetails();
    }
}
