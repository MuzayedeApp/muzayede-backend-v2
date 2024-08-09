package com.cengo.muzayedebackendv2.domain.response.admin.artist;

import java.util.UUID;

public record ArtistAdminNameResponse(
        UUID id,
        String fullName
) {
}
