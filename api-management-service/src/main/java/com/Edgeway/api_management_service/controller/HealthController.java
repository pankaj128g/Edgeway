package com.Edgeway.api_management_service.controller;

import com.Edgeway.api_management_service.dto.HealthResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/health1")
public class HealthController {

    private String serviceName;

    private String serviceDescription;

    public HealthController(@Value("${info.app.name}") String serviceName,
                            @Value("${info.app.description}") String serviceDescription)
    {
        this.serviceDescription = serviceDescription;
        this.serviceName = serviceName;
    }

    @GetMapping
    public ResponseEntity<HealthResponse> health()
    {
        return ResponseEntity.ok(
                new HealthResponse(serviceName,serviceDescription)
        );
    }
}
