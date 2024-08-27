package com.cengo.muzayedebackendv2.config.properties;

import org.springframework.boot.context.properties.ConfigurationProperties;


@ConfigurationProperties(prefix = "app")
public record AppProperties(
        String awsBaseUrl,
        Integer offerLimit,
        Integer defaultExtraTime,
        Long lotEndTimeInterval
) {
}
