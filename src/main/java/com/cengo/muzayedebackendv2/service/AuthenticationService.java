package com.cengo.muzayedebackendv2.service;

import com.auth0.jwt.exceptions.JWTVerificationException;
import com.cengo.muzayedebackendv2.domain.request.LoginRequest;
import com.cengo.muzayedebackendv2.domain.response.LoginResponse;
import com.cengo.muzayedebackendv2.security.JwtService;
import com.cengo.muzayedebackendv2.security.UserPrincipal;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Objects;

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


    public LoginResponse authenticate(LoginRequest request, HttpServletResponse response) {
        var authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.email(), request.password())
        );
        SecurityContextHolder.getContext().setAuthentication(authentication);
        var principal = (UserPrincipal) authentication.getPrincipal();
        var accessToken = jwtService.issue(principal);
        var refreshToken = jwtService.issueRefreshToken(principal);

        Cookie cookie = new Cookie("r_t_", refreshToken);
        cookie.setHttpOnly(true);
        cookie.setSecure(true);
        cookie.setPath("/");
        cookie.setMaxAge(24 * 60 * 60);
        cookie.setAttribute("SameSite", "Strict");

        response.addCookie(cookie);

        return getLoginResponse(principal, accessToken);
    }

    public LoginResponse refresh(HttpServletRequest request) {
        var refreshToken = Arrays.stream(request.getCookies()).filter(cookie -> Objects.equals(cookie.getName(), "r_t_")).findFirst().orElse(null);
        if (refreshToken == null) {
            throw new JWTVerificationException("Refresh token not found");
        }

        var principal = jwtService.verifyToken(refreshToken.getValue());
        principal = userService.getUserByEmail(principal.getEmail());

        var accessToken = jwtService.issue(principal);

        return getLoginResponse(principal, accessToken);
    }

    private LoginResponse getLoginResponse(UserPrincipal principal, String accessToken) {
        if (Boolean.TRUE.equals(principal.getIsAdmin())) {
            return LoginResponse.builder()
                    .token(accessToken)
                    .admin(true)
                    .build();
        }
        var user = userService.getLoggedInUser(principal.getUserId());
        return LoginResponse.builder()
                .token(accessToken)
                .user(user)
                .build();
    }
}
