package com.cengo.muzayedebackendv2.domain.response;

import com.cengo.muzayedebackendv2.domain.entity.enums.LotState;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record LotResponse(
        UUID id,
        String name,
        String description,
        Integer initialPrice,
        Integer finalPrice,
        LotState state,
        UUID artistId,
        UUID auctionId,
        UUID buyerId,
        Integer lotNumber,
        LocalDateTime startTime,
        LocalDateTime endTime,
        LocalDateTime extendedSaleEndTime,
        UUID winnerBidId,
        AssetResponse coverImage,
        List<AssetResponse> mediaAssets
) {
}
