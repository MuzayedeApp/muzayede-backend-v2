package com.cengo.muzayedebackendv2.config.properties;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.time.Period;

@ConfigurationProperties(prefix = "app")
public record AppProperties(
        String awsBaseUrl,
        Integer bidIncrementLimit,
        Period incomingAuctionTimePeriod,
        Integer maxOfferPriceLimit,
        Integer defaultExtraTimeInMinutes
) {
}
