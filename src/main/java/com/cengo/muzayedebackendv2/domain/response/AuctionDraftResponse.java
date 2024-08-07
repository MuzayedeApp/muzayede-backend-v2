package com.cengo.muzayedebackendv2.domain.response;

import java.util.UUID;

public record AuctionDraftResponse(
        UUID id,
        String name
) {
}
