package com.cengo.muzayedebackendv2.domain.response;

import java.util.UUID;

public record ArtistPageResponse(
        UUID id,
        String fullName,
        AssetResponse profileImage
) {
}
