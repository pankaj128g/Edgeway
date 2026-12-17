package com.Edgeway.api_management_service.dto.requestDto;


import com.Edgeway.api_management_service.entity.OrganizationStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrganizationstatusRequest {

    @NotNull(message = "Status is required")
    private OrganizationStatus status;
}
