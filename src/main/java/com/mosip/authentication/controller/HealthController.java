package com.mosip.authentication.controller;


import com.mosip.authentication.dto.HealthResponseDto;
import com.mosip.authentication.service.ServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/health")
public class HealthController {

    private ServiceImpl serviceImpl;

    public HealthController(ServiceImpl serviceImpl) {
        this.serviceImpl = serviceImpl;
    }

    @GetMapping("/details")
    public ResponseEntity<HealthResponseDto> getHealthDetails(){

        return serviceImpl.getHealthDetails();
    }
}
