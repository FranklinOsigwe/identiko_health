package com.mosip.authentication.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class HealthResponseDto {

    private String status;
    private LocalDateTime timeStamp;

    private MetaData metaData;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class MetaData{
        private String serviceName;
        private String version;
        private String environment;

    }
}
