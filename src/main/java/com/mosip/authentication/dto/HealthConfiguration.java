package com.mosip.authentication.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix="health")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class HealthConfiguration {
    private String status;
    private String environment;
    private String serviceName;
    private String version;

}
