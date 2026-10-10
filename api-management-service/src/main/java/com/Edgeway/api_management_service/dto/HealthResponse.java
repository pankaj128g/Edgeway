package com.Edgeway.api_management_service.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class HealthResponse {

    private String serviceName;

    private String serviceDescription;
}
