package com.mosip.authentication.controller;

import com.mosip.authentication.dto.AuditRequest;
import com.mosip.authentication.entity.AuditEvent;
import com.mosip.authentication.service.ServiceImpl;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/audit")
@RequiredArgsConstructor
public class AuditController {

    private ServiceImpl serviceImpl;
    @PostMapping("/log")
    @Operation(summary = "Log an audit event", description = "Stores eventType, description, and userId")
    public ResponseEntity<?> logEvent(@Valid @RequestBody AuditRequest request) {
        AuditEvent saved = serviceImpl.logEvent(request);
        return ResponseEntity.ok(
                new Response("SUCCESS", "Event logged successfully", saved.getEventId(), saved.getTimestamp())
        );
    }

    record Response(String status, String message, Object eventId, Object timestamp) {}
}

