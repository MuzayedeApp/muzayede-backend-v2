package com.cengo.muzayedebackendv2.domain.response;

import java.util.UUID;

public record ArtistNameResponse(
        UUID id,
        String fullName
) {
}
