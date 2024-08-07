package com.cengo.muzayedebackendv2.domain.response;

import java.util.UUID;

public record ArtistResponse(
        UUID id,
        String fullName,
        String summary,
        AssetResponse profileImage
) {
}
