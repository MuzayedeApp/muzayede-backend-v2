package com.cengo.muzayedebackendv2.domain.entity.enums;

public enum ProductState {
    DRAFT,
    ON_SALE,
    SOLD;

    public Boolean isUpdatable() {
        return this == DRAFT;
    }
}
