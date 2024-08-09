package com.cengo.muzayedebackendv2.domain.response.bid;

import java.time.Instant;
import java.util.UUID;

public record BidLotResponse(
        UUID userId,
        Instant bidTime,
        Integer price
) {
}
