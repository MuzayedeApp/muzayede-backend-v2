package com.cengo.muzayedebackendv2.domain.entity.enums;

public enum ProductState {
    DRAFT(true),
    ON_SALE(false),
    SOLD(false);

    private final Boolean updatable;

    ProductState(Boolean updatable) {
        this.updatable = updatable;
    }

    public Boolean isUpdatable() {
        return updatable;
    }
}
