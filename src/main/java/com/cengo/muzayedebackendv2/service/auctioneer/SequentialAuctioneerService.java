package com.cengo.muzayedebackendv2.service.auctioneer;

import com.cengo.muzayedebackendv2.config.properties.AppProperties;
import com.cengo.muzayedebackendv2.domain.dto.BidDTO;
import com.cengo.muzayedebackendv2.domain.dto.OfferResultDTO;
import com.cengo.muzayedebackendv2.domain.entity.Offer;
import com.cengo.muzayedebackendv2.service.offer.OfferPriceHelper;
import com.cengo.muzayedebackendv2.service.validation.OfferCompetitionValidatorService;
import lombok.Builder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@RequiredArgsConstructor
@Service
public class SequentialAuctioneerService implements AuctioneerService {

    private final OfferPriceHelper offerPriceHelper;
    private final OfferCompetitionValidatorService validatorService;
    private final AppProperties appProperties;

    @Override
    public OfferResultDTO getResult(Offer newOffer, Offer currentWinningOffer, int price) {
        List<BidDTO> givenBids = new ArrayList<>();

        if(currentWinningOffer == null) {
            var newPrice = increasePrice(price);
            addNewBid(givenBids, newOffer, newPrice);
            OfferResultDTO.builder()
                    .winnerOffer(newOffer)
                    .updatedPrice(newPrice)
                    .hasNewOfferWon(true)
                    .isBuyerReplaced(false)
                    .givenBids(givenBids)
                    .build();
        }

        validatorService.validateOffers(currentWinningOffer, newOffer, price);

        var buyerManager = BuyerManager.builder()
                .waitingBuyer(new Buyer(currentWinningOffer, true))
                .nextBuyer( new Buyer(newOffer, false))
                .build();

        var loopCount = 0;
        var currentPrice = price;
        while(appProperties.maxOfferPriceLimit() > loopCount){
            currentPrice = increasePrice(price);
            var currentBuyer = buyerManager.getNextBuyer();

            if(!currentBuyer.raiseToNewPrice(currentPrice)) {
                // if current buyer is initial winner and offers are same even though it cannot raise it has a right to give same bid
                if(currentBuyer.isInitialWinner() && buyerManager.isBuyerOffersSame()){
                    givenBids.add(givenBids.getLast().copyForDifferentUser(currentBuyer.offer().getUserId()));
                }
                break;
            }
            addNewBid(givenBids, currentBuyer.offer(), currentPrice);
            loopCount++;
        }

        var winner = buyerManager.getNextBuyer();

        return OfferResultDTO.builder()
                .winnerOffer(winner.offer())
                .updatedPrice(givenBids.getLast().price())
                .hasNewOfferWon(winner.offer() == newOffer)
                .isBuyerReplaced(winner.getUserId() == newOffer.getUserId())
                .givenBids(givenBids)
                .build();
    }

    private void addNewBid(List<BidDTO> givenBids , Offer offer, int price) {
        var newBid = BidDTO.builder()
                .offerId(offer.getId())
                .userId(offer.getUserId())
                .price(price)
                .time(offer.getTime())
                .build();
        givenBids.add(newBid);
    }

    private int increasePrice(int price) {
        return offerPriceHelper.getNextOfferPrice(price);
    }

    record Buyer(Offer offer, boolean isInitialWinner) {

        boolean raiseToNewPrice(int newPrice) {
            return offer.getPrice() >= newPrice;
        }

        UUID getUserId() {
            return offer.getUserId();
        }
    }

    @Builder
    static class BuyerManager{

        private Buyer waitingBuyer;
        private Buyer nextBuyer;

        public boolean isBuyerOffersSame(){
            return Objects.equals(waitingBuyer.offer().getPrice(), nextBuyer.offer().getPrice());
        }

        public Buyer getNextBuyer() {
            var buyerToReturn = nextBuyer;
            switchBuyers();
            return buyerToReturn;
        }

        private void switchBuyers() {
            var temp = waitingBuyer;
            waitingBuyer = nextBuyer;
            nextBuyer = temp;
        }
    }
}
