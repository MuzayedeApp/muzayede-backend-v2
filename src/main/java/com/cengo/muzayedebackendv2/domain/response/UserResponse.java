package com.cengo.muzayedebackendv2.domain.response;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDate;
import java.util.UUID;

public record UserResponse (
        UUID id,
        String name,
        String surname,
        String email,
        String phone,
        String address,
        @JsonFormat(pattern = "dd-MM-yyyy")
        LocalDate birthDate,
        Boolean approved
) {
}
