package com.cengo.muzayedebackendv2.domain.dto;

import com.cengo.muzayedebackendv2.domain.entity.enums.UserRole;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.UUID;

public record UserDTO (
    UUID id,
    String email,
    @JsonIgnore String password,
    Boolean approved,
    UserRole role
) {
}
