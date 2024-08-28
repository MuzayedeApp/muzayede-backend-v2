package com.cengo.muzayedebackendv2.domain.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Getter
public enum NotificationType {
    PRODUCT("Ürün satın alımı onaylandı."), //TODO link location
    BID("Teklifiniz geçildi.");

    @Setter
    private String baseUrl;
    private final String message;

    NotificationType(String message) {
        this.message = message;
    }

    public String getLink(UUID id) {
        if (this == BID) return baseUrl + "lots/" + id;
        return baseUrl;
    }

    @Component
    @RequiredArgsConstructor
    public static class NotificationInitializer implements CommandLineRunner {

        @Value("${notification.baseUrl}")
        private String baseUrl;

        @Override
        public void run(String... args) {
            for (NotificationType type : NotificationType.values()) {
                type.setBaseUrl(baseUrl);
            }
        }
    }
}
