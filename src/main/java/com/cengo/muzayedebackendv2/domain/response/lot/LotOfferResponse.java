package com.cengo.muzayedebackendv2.domain.response.lot;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record LotOfferResponse(
        UUID id,
        Integer price,
        LocalDateTime time,
        List<LotOfferAssociatedBidsResponse> associatedBids
) {

    public record LotOfferAssociatedBidsResponse(
            Integer price,
            LocalDateTime time
    ){ }
}
