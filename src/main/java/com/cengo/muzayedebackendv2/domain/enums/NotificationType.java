package com.cengo.muzayedebackendv2.domain.enums;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;

import java.util.UUID;

@Getter
public enum NotificationType {
    PRODUCT("Ürün satın alımı onaylandı."), //TODO link location
    BID("Teklifiniz geçildi.");

    @Value("${notification.baseUrl}")
    private String baseUrl;
    private final String message;

    NotificationType(String message) {
        this.message = message;
    }

    public String getLink(UUID id) {
        if (this == BID) return baseUrl + "lots/" + id;
        return baseUrl;
    }
}
