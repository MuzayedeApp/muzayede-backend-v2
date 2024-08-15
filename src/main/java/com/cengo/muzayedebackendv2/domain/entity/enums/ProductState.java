package com.cengo.muzayedebackendv2.domain.entity.enums;

public enum ProductState {
    ON_SALE("SATIŞTA"),
    SALE_REQUEST("SATILDI"),
    SOLD("SATILDI");

    private String bannerText;

    ProductState(String bannerText) {
        this.bannerText = bannerText;
    }

    public Boolean isUpdatable() {
        return this == ON_SALE;
    }

    public String getBannerText() {
        return bannerText;
    }
}
