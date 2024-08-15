package com.cengo.muzayedebackendv2.domain.response;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;

@Builder
public record GiveOfferResponse(
        @NotBlank boolean isSuccess,
        @NotBlank String message
) { }
