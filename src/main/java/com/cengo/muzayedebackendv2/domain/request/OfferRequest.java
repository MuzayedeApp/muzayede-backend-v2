package com.cengo.muzayedebackendv2.domain.request;

import jakarta.validation.constraints.NotBlank;
import java.util.UUID;

public record OfferRequest(
        @NotBlank UUID lotId,
        @NotBlank Integer price
) { }
