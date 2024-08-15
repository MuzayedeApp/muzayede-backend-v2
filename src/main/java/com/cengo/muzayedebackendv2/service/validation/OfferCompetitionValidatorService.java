package com.cengo.muzayedebackendv2.service.validation;

import com.cengo.muzayedebackendv2.domain.entity.Offer;
import com.cengo.muzayedebackendv2.exception.BadRequestException;
import com.cengo.muzayedebackendv2.exception.message.ErrorMessage;
import com.cengo.muzayedebackendv2.service.offer.OfferPriceHelper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OfferCompetitionValidatorService extends ValidationService{

    private final OfferPriceHelper offerPriceHelper;

    public void validateOffers(Offer currentWinningOffer, Offer newOffer, int currentPrice) {
        checkNewOfferPrice(newOffer, currentPrice);
        checkNewOfferPriceIsBigger(currentWinningOffer, newOffer);
    }

    private void checkNewOfferPrice(Offer offer, int price) {
        check(offerPriceHelper.isOfferValidForPrice(offer.getPrice(), price), new BadRequestException(ErrorMessage.INVALID_OFFER_PRICE));
    }

    private void checkNewOfferPriceIsBigger(Offer currentWinningOffer, Offer newOffer){
        check(newOffer.getPrice() > currentWinningOffer.getPrice(), new BadRequestException(ErrorMessage.OFFER_NOT_GRATER_THAN_EXISTING_OFFER));
    }
}
