package com.cengo.muzayedebackendv2.domain.response;

import java.util.List;
import java.util.UUID;

public record ArtistResponse(
        UUID id,
        String fullName,
        String summary,
        String biography,
        AssetResponse profileImage,
        List<AssetResponse> workAssets,
        List<ArtistBiographyVideoResponse> videoUrls
) {
}
