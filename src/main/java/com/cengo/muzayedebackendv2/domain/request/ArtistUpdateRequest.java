package com.cengo.muzayedebackendv2.domain.request;

import jakarta.validation.constraints.NotBlank;

public record ArtistUpdateRequest(
        @NotBlank String fullName,
        @NotBlank String summary,
        @NotBlank String biography
) {
}
