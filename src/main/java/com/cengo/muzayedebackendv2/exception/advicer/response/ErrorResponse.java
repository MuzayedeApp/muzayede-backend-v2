package com.cengo.muzayedebackendv2.exception.advicer.response;

import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.time.Instant;

@Builder
public record ErrorResponse(
        @NotNull Instant timestamp,
        String title,
        @NotNull String message,
        @NotNull String description,
        @NotNull int httpCode
) {
}
