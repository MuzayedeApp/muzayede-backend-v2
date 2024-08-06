package com.cengo.muzayedebackendv2.domain.response;

import java.time.LocalDateTime;
import java.util.UUID;

public record AuctionResponse(
        UUID id,
        String name,
        String description,
        LocalDateTime startDate,
        LocalDateTime endDate,
        AssetResponse coverAsset
) {
}
