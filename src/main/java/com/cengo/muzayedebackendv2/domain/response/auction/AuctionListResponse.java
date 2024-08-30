package com.cengo.muzayedebackendv2.domain.response.auction;

import com.cengo.muzayedebackendv2.domain.response.AssetResponse;

import java.time.LocalDateTime;
import java.util.UUID;

public record AuctionListResponse(
        UUID id,
        String name,
        String description,
        AssetResponse coverImage,
        Integer auctionNumber,
        LocalDateTime startTime,
        LocalDateTime endTime,
        Integer remainingTimeInMinutes,
        String infoText
) { }



