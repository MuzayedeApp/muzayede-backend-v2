package com.cengo.muzayedebackendv2.controller;

import com.cengo.muzayedebackendv2.domain.request.LoginRequest;
import com.cengo.muzayedebackendv2.domain.response.LoginResponse;
import com.cengo.muzayedebackendv2.service.AuthenticationService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthenticationController {
    private final AuthenticationService authenticationService;

    public AuthenticationController(AuthenticationService authenticationService) {
        this.authenticationService = authenticationService;
    }

    @PostMapping
    public ResponseEntity<LoginResponse> save(@RequestBody @Valid LoginRequest loginRequest, HttpServletResponse response) {
        return ResponseEntity.ok(authenticationService.authenticate(loginRequest, response));
    }

    @GetMapping("/refresh")
    public ResponseEntity<LoginResponse> refresh(HttpServletRequest request) {
        return ResponseEntity.ok(authenticationService.refresh(request));
    }
}
