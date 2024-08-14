package com.cengo.muzayedebackendv2.domain.entity.enums;

public enum ProductState {
    ON_SALE,
    SALE_REQUEST,
    SOLD;

    public Boolean isUpdatable() {
        return this == ON_SALE;
    }
}
