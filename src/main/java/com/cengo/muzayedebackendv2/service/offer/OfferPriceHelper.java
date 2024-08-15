package com.cengo.muzayedebackendv2.service.offer;

import com.cengo.muzayedebackendv2.domain.entity.Offer;

import java.util.List;

public interface OfferPriceHelper {
    List<Integer> getNextNOfferPrices(int price, int offer);
    Integer getNextOfferPrice(int price);
    boolean isOfferValidForPrice(int offer, int price);
}
