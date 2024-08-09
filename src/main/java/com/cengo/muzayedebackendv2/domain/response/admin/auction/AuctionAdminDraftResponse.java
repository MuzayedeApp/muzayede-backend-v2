package com.cengo.muzayedebackendv2.domain.response.admin.auction;

import java.util.UUID;

public record AuctionAdminDraftResponse(
        UUID id,
        String name
) {
}
