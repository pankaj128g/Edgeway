package com.Edgeway.api_management_service.dto.responseDto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class LoginResponse {

    private String token;
    private String tokenType;
    private long expireInSeconds;
    private String role;
    private Long organizationId;
}
