package com.cengo.muzayedebackendv2.domain.response.lot;

import com.cengo.muzayedebackendv2.domain.response.AssetResponse;

import java.util.List;

public record LotWinningResponse(
        String name,
        String description,
        String artistName,
        AssetResponse coverImage,
        List<AssetResponse> assets,
        Integer currentPrice
) {
}
