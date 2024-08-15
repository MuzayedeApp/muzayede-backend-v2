package com.cengo.muzayedebackendv2.service.auctioneer;

import com.cengo.muzayedebackendv2.domain.dto.OfferResultDTO;
import com.cengo.muzayedebackendv2.domain.entity.Offer;

public interface AuctioneerService {

    OfferResultDTO getResult(Offer newOffer, Offer currentWinningOffer, int price);

}
