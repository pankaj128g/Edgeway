package com.Edgeway.api_management_service.controller;

import com.Edgeway.api_management_service.dto.requestDto.LoginRequest;
import com.Edgeway.api_management_service.dto.responseDto.LoginResponse;
import com.Edgeway.api_management_service.service.AuthenticationService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/auth/")
public class AuthenticationController {

    private final AuthenticationService authenticationService;
    public AuthenticationController(AuthenticationService authenticationService)
    {
        this.authenticationService = authenticationService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody @Valid LoginRequest loginRequest)
    {
        return ResponseEntity.ok(authenticationService.login(loginRequest));
    }
}
