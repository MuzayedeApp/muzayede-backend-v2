package com.cengo.muzayedebackendv2.domain.message;

import lombok.Builder;
import java.time.LocalDateTime;
import java.util.UUID;

@Builder
public record NewOfferGivenMessage(
        UUID lotId,
        Integer lotPrice,
        Integer nextPrice,
        UUID userId,
        LocalDateTime offerTime,
        Integer extraTime
) {}
