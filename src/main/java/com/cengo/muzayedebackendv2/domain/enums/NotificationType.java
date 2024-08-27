package com.cengo.muzayedebackendv2.domain.enums;

import lombok.Getter;

@Getter
public enum NotificationType {
    PRODUCT("Ürün satın alımı onaylandı."),
    BID("Teklifiniz geçildi.");

    private final String message;

    NotificationType(String message) {
        this.message = message;
    }
}
