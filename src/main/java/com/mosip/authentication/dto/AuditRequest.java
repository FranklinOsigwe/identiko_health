package com.mosip.authentication.dto;


import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AuditRequest {

    @NotBlank(message = "eventType is required")
    private String eventType;

    private String description;

    @NotBlank(message = "userId is required")
    private String userId;
}
