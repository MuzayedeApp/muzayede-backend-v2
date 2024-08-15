package com.cengo.muzayedebackendv2.config.offer;

import jakarta.annotation.Nonnull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

public class OfferInterval implements Iterable<OfferInterval> {

    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    // inclusive
    private final int minPrice;
    // exclusive
    private final int maxPrice;
    private final int raiseAmount;
    private final List<Integer> pricesOnRange = new ArrayList<>();

    private OfferInterval nextInterval;

    public OfferInterval(int minPrice, int maxPrice, int raiseAmount) {
        this.minPrice = minPrice;
        this.maxPrice = maxPrice;
        this.raiseAmount = raiseAmount;
    }

    public boolean contains(int price) {
        return minPrice <= price && price < maxPrice;
    }

    public int getNextPrice(int price) {
        if (!contains(price)) {
            logger.warn("Price ({}) is out of range for interval {}", price, this);
            throw new NoSuchElementException();
        }
        return price + raiseAmount;
    }

    private void linkWith(OfferInterval next){
        nextInterval = next;
    }

    @Nonnull
    @Override
    public Iterator<OfferInterval> iterator() {
        return new Iterator<>() {
            @Override
            public boolean hasNext() {
                return nextInterval != null;
            }

            @Override
            public OfferInterval next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                return nextInterval;
            }
        };
    }

    @Override
    public String toString() {
        return "OfferInterval{" +
                "minPrice=" + minPrice +
                ", maxPrice=" + maxPrice +
                ", raiseAmount=" + raiseAmount +
                ", nextIntervalPresent=" + (nextInterval != null) +
                '}';
    }

    protected static OfferInterval constructChain(OfferInterval first, OfferInterval... subsequentIntervals) {
        var head = first;
        for(OfferInterval nextInterval : subsequentIntervals) {
            head.linkWith(nextInterval);
            head = nextInterval;
        }
        return first;
    }
}
