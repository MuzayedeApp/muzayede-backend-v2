package com.cengo.muzayedebackendv2.domain.response;

import java.util.UUID;

public record ArtistListResponse(
        UUID id,
        String fullName,
        AssetResponse profileImage
) {
}
