package com.cengo.muzayedebackendv2.domain;

import com.cengo.muzayedebackendv2.domain.response.AssetResponse;
import java.time.LocalDateTime;
import java.util.UUID;

public record LotUserWatchlistResponse(
        UUID lotId,
        UUID watchlistId,
        Integer lotNumber,
        String name,
        String description,
        String artistName,
        AssetResponse coverImage,
        LocalDateTime saleEndTime,
        Boolean isBiddingEnabled,
        Boolean isCurrentAuction,
        Boolean isBidPlaced,
        Boolean isWinner,
        Integer bidCount,
        Integer currentPrice,
        String bannerText
) {
}
