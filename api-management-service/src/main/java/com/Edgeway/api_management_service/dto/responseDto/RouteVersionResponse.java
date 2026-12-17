package com.Edgeway.api_management_service.dto.responseDto;

import com.Edgeway.api_management_service.entity.RouteConfigurationVersion;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
public class RouteVersionResponse {

    private Long Id;
    private String routeId;
    private Long versionNumber;
    private String changeType;
    private String configurationSnapshot;
    private LocalDateTime createdAt;


    public static RouteVersionResponse from(RouteConfigurationVersion version)
    {
      return new RouteVersionResponse(
              version.getId(),
              version.getRouteId(),
              version.getVersionNumber(),
              version.getChangeType(),
              version.getConfigurationSnapshot(),
              version.getCreatedAt());
    }
}
