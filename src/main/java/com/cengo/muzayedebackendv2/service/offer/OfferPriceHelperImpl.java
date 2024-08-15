package com.cengo.muzayedebackendv2.service.offer;

import com.cengo.muzayedebackendv2.config.offer.OfferInterval;
import com.cengo.muzayedebackendv2.config.properties.AppProperties;
import com.cengo.muzayedebackendv2.exception.InternalServerException;
import jakarta.annotation.Nonnull;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import java.util.LinkedList;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class OfferPriceHelperImpl implements OfferPriceHelper {
    
    private final Logger logger = LoggerFactory.getLogger(OfferPriceHelperImpl.class);

    private final OfferInterval offerPriceIntervals;
    private final AppProperties appProperties;

    @Override
    public List<Integer> getNextNOfferPrices(int price, int n) {
        if(n < 1){
            logger.error("GetNextNOfferPrices called with illegal parameter n : {}", n);
            throw new InternalServerException();
        }
        var pricesResult = new LinkedList<Integer>();

        var matchedOfferInterval = getMatchedOfferInterval(price);

        var currentPrice = price;
        for(var currentInterval: matchedOfferInterval){
            try {
                currentPrice = currentInterval.getNextPrice(currentPrice);
                pricesResult.add(currentPrice);
                if(pricesResult.size() >= n) break;
            }catch (NoSuchElementException ex){
                logger.info("Switching next interval if exist. Current offer interval ({}) does not contain the price: {}", currentInterval, currentPrice);
            }
        }

        return pricesResult;
    }

    @Override
    public Integer getNextOfferPrice(int price) {
        var matchedOfferInterval = getMatchedOfferInterval(price);
        var nextPrice =  matchedOfferInterval.getNextPrice(price);
        logger.info("getNextOfferPrice is called with price {} and is about to return {}", price, nextPrice);
        return nextPrice;
    }

    @Override
    public boolean isOfferValidForPrice(int offer, int price) {
        var validOfferPrices = getNextNOfferPrices(price, appProperties.maxOfferPriceLimit());

        if(validOfferPrices.contains(offer)) return true;

        logger.error("Given offer {} is not valid for the valid options: {}", offer, validOfferPrices);
        return false;
    }

    @Nonnull
    private OfferInterval getMatchedOfferInterval(int price){
        for(var currentInterval: offerPriceIntervals){
            if(currentInterval.contains(price)) return currentInterval;
        }

        logger.warn("Offer interval not found. Given price was {}.", price);
        throw  new InternalServerException();
    }
}
