package com.cengo.muzayedebackendv2.service.validation;

import com.cengo.muzayedebackendv2.domain.entity.Auction;
import com.cengo.muzayedebackendv2.domain.entity.Lot;
import com.cengo.muzayedebackendv2.domain.entity.Offer;
import com.cengo.muzayedebackendv2.domain.entity.enums.AuctionState;
import com.cengo.muzayedebackendv2.domain.entity.enums.LotState;
import com.cengo.muzayedebackendv2.exception.BadRequestException;
import com.cengo.muzayedebackendv2.exception.message.ErrorMessage;
import org.springframework.stereotype.Service;

@Service
public class NewOfferValidatorService extends ValidationService {


    public void validateGivenOffer(Offer offer, Lot lot, Auction auction) {
        checkAuctionState(auction);
        checkLotState(lot);
        checkOfferTime(offer, lot);
        checkOfferPrice(offer, lot);
    }

    private void checkAuctionState(Auction auction){
        check(auction.getState() == AuctionState.STARTED, new BadRequestException(ErrorMessage.AUCTION_NOT_STARTED));
    }

    private void checkLotState(Lot lot){
        check(lot.getState() == LotState.ON_SALE, new BadRequestException(ErrorMessage.LOT_STATE_NOT_SUITABLE_FOR_OFFER));
    }

    private void checkOfferTime(Offer offer, Lot lot){
        check(offer.getTime().isAfter(lot.getFinalSaleEndTime()), new BadRequestException(ErrorMessage.LOT_SALE_TIME_ENDED));
    }

    private void checkOfferPrice(Offer offer, Lot lot){
        check(offer.getPrice() <= lot.getCurrentPrice(), new BadRequestException((ErrorMessage.OFFER_NOT_GRATER_THAN_LOT_PRICE)));
    }
}
