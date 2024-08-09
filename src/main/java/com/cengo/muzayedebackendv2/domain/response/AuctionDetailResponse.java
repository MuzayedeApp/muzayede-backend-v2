package com.cengo.muzayedebackendv2.domain.response;

import java.time.LocalDateTime;
import java.util.UUID;

public record AuctionDetailResponse(
        UUID id,
        String name,
        String description,
        LocalDateTime startTime,
        LocalDateTime endTime,
        AssetResponse coverAsset
) {
}
