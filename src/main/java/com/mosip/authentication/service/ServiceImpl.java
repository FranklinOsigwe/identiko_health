package com.mosip.authentication.service;

import com.mosip.authentication.dto.AuditRequest;
import com.mosip.authentication.dto.HealthConfiguration;
import com.mosip.authentication.dto.HealthResponseDto;
import com.mosip.authentication.entity.AuditEvent;
import com.mosip.authentication.repository.AuditRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;

@Service

public class ServiceImpl {

    private HealthConfiguration healthConfiguration;
    private AuditRepository auditRepository;

    public ServiceImpl(HealthConfiguration healthConfiguration, AuditRepository auditRepository){
        this.healthConfiguration = healthConfiguration;
        this.auditRepository = auditRepository;
    }

    public ResponseEntity<HealthResponseDto> getHealthDetails(){


        HealthResponseDto healthResponseDto = new HealthResponseDto();

        healthResponseDto.setStatus(healthConfiguration.getStatus());
        healthResponseDto.setTimeStamp(LocalDateTime.now());
        healthResponseDto.setMetaData(new HealthResponseDto.MetaData(healthConfiguration.getServiceName(), healthConfiguration.getVersion(), healthConfiguration.getEnvironment()));


        if(healthConfiguration.getStatus().equalsIgnoreCase("UP")){
            return ResponseEntity.ok(healthResponseDto);
        }
        return ResponseEntity.internalServerError().body(healthResponseDto);
    }

    public AuditEvent logEvent(AuditRequest request) {
        AuditEvent event = AuditEvent.builder()
                .eventType(request.getEventType())
                .description(request.getDescription())
                .userId(request.getUserId())
                .timestamp(Instant.now())
                .build();

        return auditRepository.save(event);
    }
}
