package com.cengo.muzayedebackendv2.domain.response.bid;

import java.time.LocalDateTime;
import java.util.UUID;

public record BidLotResponse(
        UUID userId,
        LocalDateTime time,
        Integer price
) {
}
