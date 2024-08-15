package com.cengo.muzayedebackendv2.service;

import com.cengo.muzayedebackendv2.domain.dto.OfferResultDTO;
import com.cengo.muzayedebackendv2.domain.entity.Bid;
import com.cengo.muzayedebackendv2.domain.entity.Lot;
import com.cengo.muzayedebackendv2.domain.entity.Offer;
import com.cengo.muzayedebackendv2.domain.message.NewOfferGivenMessage;
import com.cengo.muzayedebackendv2.domain.request.OfferRequest;
import com.cengo.muzayedebackendv2.domain.response.GiveOfferResponse;
import com.cengo.muzayedebackendv2.exception.BidConflictException;
import com.cengo.muzayedebackendv2.exception.InternalServerException;
import com.cengo.muzayedebackendv2.mapper.BidMapper;
import com.cengo.muzayedebackendv2.mapper.OfferMapper;
import com.cengo.muzayedebackendv2.repository.OfferRepository;
import com.cengo.muzayedebackendv2.service.auctioneer.AuctioneerService;
import com.cengo.muzayedebackendv2.service.base.BaseEntityService;
import com.cengo.muzayedebackendv2.service.offer.OfferPriceHelper;
import com.cengo.muzayedebackendv2.service.validation.NewOfferValidatorService;
import com.cengo.muzayedebackendv2.util.LotExtraTimeManager;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

@Service
public class OfferService extends BaseEntityService<Offer, OfferRepository> {

    private static final String SUCCESSFUL_BID_MESSAGE = "Teklifinizi başarıyla verdiniz. Güncel kazanan sizsiniz";
    private static final String UNSUCCESSFUL_BID_MESSAGE = "En yüksek teklifin altında kaldınız. Lütfen daha yüksek teklif vermeyi deneyiniz";

    private final OfferMapper offerMapper = OfferMapper.INSTANCE;
    private final BidMapper bidMapper = BidMapper.INSTANCE;

    private final NewOfferValidatorService newOfferValidatorService;
    private final LotService lotService;
    private final AuctionService auctionService;
    private final BidService bidService;
    private final AuctioneerService auctioneerService;
    private final LotExtraTimeManager lotExtraTimeManager;
    private final OfferPriceHelper offerPriceHelper;

    protected OfferService(
            OfferRepository repository,
            NewOfferValidatorService newOfferValidatorService,
            LotService lotService,
            AuctionService auctionService,
            BidService bidService,
            AuctioneerService auctioneerService,
            LotExtraTimeManager lotExtraTimeManager, OfferPriceHelper offerPriceHelper
    ) {
        super(repository);
        this.newOfferValidatorService = newOfferValidatorService;
        this.lotService = lotService;
        this.auctionService = auctionService;
        this.bidService = bidService;
        this.auctioneerService = auctioneerService;
        this.lotExtraTimeManager = lotExtraTimeManager;
        this.offerPriceHelper = offerPriceHelper;
    }

    @Retryable(
            maxAttempts = 3,
            retryFor = {BidConflictException.class}
    )
    @Transactional
    public GiveOfferResponse giveOffer(OfferRequest offerRequest, UUID buyerId) {
        var offer = offerMapper.convertToOffer(offerRequest, buyerId);
        var lot = lotService.getLotById(offer.getLotId());
        var auction = auctionService.getAuctionById(lot.getAuctionId());
        newOfferValidatorService.validateGivenOffer(offer, lot, auction);

        Optional<UUID> winnerBidId = Optional.ofNullable(lot.getWinnerBidId());
        Optional<Bid> winnerBid = winnerBidId.map(bidService::getBidById);
        Offer currentWinningOffer = winnerBid
                .map(bid -> getById(bid.getOfferId()))
                .orElse(null);

        if(currentWinningOffer != null && isOfferOwnersSame(currentWinningOffer, offer)){
            updateOfferWithNewPrice(currentWinningOffer, offer.getPrice());
            return getSuccessfulGiveOfferResponse();
        }

        offer = save(offer);

       var offerResult =  auctioneerService.getResult(offer, currentWinningOffer, lot.getCurrentPrice());

       var lotId = lot.getId();
       var newBids = offerResult.givenBids().stream()
               .map( bidDTO -> bidMapper.converToBid(bidDTO, lotId) )
               .toList();
       newBids = bidService.saveAll(newBids);

       lot.setFinalPrice(offerResult.updatedPrice());
       lot.setWinnerBidId(newBids.getLast().getId());
       var extraTime = extendLotEndTimeIfNecessary(lot, offer);
       lot = lotService.save(lot);

       if(offerResult.isBuyerReplaced()){
           // notify old winner
       }

       var pushMessage = prepareNewOfferGivenMessage(lot, offer, extraTime);
       var response = offerResult.hasNewOfferWon() ? getSuccessfulGiveOfferResponse() : getUnsuccessfulGiveOfferResponse();

       // soketten pushMessage gönder

       return response;
    }

    private boolean isOfferOwnersSame(Offer first, Offer second) {
        return first.getUserId() == second.getUserId();
    }

    private void updateOfferWithNewPrice(Offer offer, Integer newPrice) {
        if(offer.getPrice() > newPrice) throw new InternalServerException();
        offer.setPrice(newPrice);
        save(offer);
    }

    private int extendLotEndTimeIfNecessary(Lot lot, Offer offer){
        var extraTime =  lotExtraTimeManager.getAuctionExtraTime(
                lot.getEndTime(),
                lot.getExtendedEndTime(),
                offer.getTime()
        );

        if(extraTime > 0) lot.setExtendedEndTime(lot.getEndTime().plusMinutes(extraTime));

        return extraTime;
    }


    private NewOfferGivenMessage prepareNewOfferGivenMessage(Lot lot, Offer offer, Integer extraTimeInMinutes){
        return NewOfferGivenMessage.builder()
                .lotId(lot.getId())
                .lotPrice(lot.getCurrentPrice())
                .nextPrice(offerPriceHelper.getNextOfferPrice(lot.getCurrentPrice()))
                .userId(offer.getUserId())
                .offerTime(offer.getTime())
                .extraTime(extraTimeInMinutes)
                .build();
    }

    private GiveOfferResponse prepareGiveOfferResponse(OfferResultDTO offerResult){
        var isSuccess = offerResult.hasNewOfferWon();
        return GiveOfferResponse.builder()
                .isSuccess(isSuccess)
                .message(isSuccess ? SUCCESSFUL_BID_MESSAGE : UNSUCCESSFUL_BID_MESSAGE)
                .build();
    }

    private GiveOfferResponse getSuccessfulGiveOfferResponse(){
        return new GiveOfferResponse(true, SUCCESSFUL_BID_MESSAGE);
    }

    private GiveOfferResponse getUnsuccessfulGiveOfferResponse(){
        return new GiveOfferResponse(false, UNSUCCESSFUL_BID_MESSAGE);
    }
}
