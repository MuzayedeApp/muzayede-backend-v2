package com.cengo.muzayedebackendv2.security;

import com.cengo.muzayedebackendv2.domain.entity.enums.UserRole;
import com.cengo.muzayedebackendv2.service.UserService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;


@Component
public class UserDetailServiceImpl implements UserDetailsService {
    private final UserService userService;

    @Value("${spring.security.admin.name}")
    private String adminEmail;
    @Value("${spring.security.admin.password}")
    private String adminPassword;

    public UserDetailServiceImpl(UserService userService) {
        this.userService = userService;
    }

    @Override
    public UserDetails loadUserByUsername(String email) {
        if (email.equals(adminEmail)) {
            return UserPrincipal.builder()
                    .userId(UUID.randomUUID())
                    .email(adminEmail)
                    .password(adminPassword)
                    .authorities(List.of(new SimpleGrantedAuthority(UserRole.ADMIN.toString())))
                    .approved(true)
                    .isAdmin(true)
                    .build();
        }

        return userService.getUserByEmail(email);
    }
}
