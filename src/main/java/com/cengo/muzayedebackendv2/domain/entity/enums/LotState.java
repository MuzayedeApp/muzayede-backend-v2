package com.cengo.muzayedebackendv2.domain.entity.enums;

public enum LotState {
    DRAFT(true),
    READY(false),
    ON_SALE(false),
    SOLD(false),
    NOT_SOLD(false),
    NOT_FOR_SALE(false),
    WAITING_FOR_APPROVAL(false),
    WAITING_FOR_PAYMENT(false);

    private final Boolean deletable;

    LotState(Boolean deletable) {
        this.deletable = deletable;
    }

    public Boolean isDeletable() {
        return deletable;
    }
}
