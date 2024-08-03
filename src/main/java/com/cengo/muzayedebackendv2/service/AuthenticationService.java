package com.cengo.muzayedebackendv2.service;

import com.cengo.muzayedebackendv2.domain.request.LoginRequest;
import com.cengo.muzayedebackendv2.domain.response.LoginResponse;
import com.cengo.muzayedebackendv2.security.JwtService;
import com.cengo.muzayedebackendv2.security.UserPrincipal;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class AuthenticationService {
    private final JwtService jwtService;
    private final UserService userService;
    private final AuthenticationManager authenticationManager;

    public AuthenticationService(JwtService jwtService, UserService userService, AuthenticationManager authenticationManager) {
        this.jwtService = jwtService;
        this.userService = userService;
        this.authenticationManager = authenticationManager;
    }


    public LoginResponse login(LoginRequest request) {
        var authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.email(), request.password())
        );
        SecurityContextHolder.getContext().setAuthentication(authentication);
        var principal = (UserPrincipal) authentication.getPrincipal();
        var token = jwtService.issue(principal);

        if (Boolean.TRUE.equals(principal.getIsAdmin())) {
            return LoginResponse.builder()
                    .token(token)
                    .admin(true)
                    .build();
        }
        var user = userService.getLoggedInUser(principal.getUserId());
        return LoginResponse.builder()
                .token(token)
                .user(user)
                .build();
    }
}
