package com.cengo.muzayedebackendv2.domain.request;

import jakarta.validation.constraints.NotBlank;

import java.time.LocalDateTime;


public record AuctionSaveRequest (
        @NotBlank String name,
        @NotBlank String description,
        @NotBlank LocalDateTime startDate,
        @NotBlank LocalDateTime endDate
) {
}
