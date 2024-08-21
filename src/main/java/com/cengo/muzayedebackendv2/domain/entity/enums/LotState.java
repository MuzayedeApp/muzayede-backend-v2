package com.cengo.muzayedebackendv2.domain.entity.enums;

public enum LotState {
    DRAFT,
    READY,
    ON_SALE,
    SOLD,
    NOT_SOLD,
    NOT_FOR_SALE,
    WAITING_FOR_APPROVAL,
    WAITING_FOR_PAYMENT;


    public Boolean isUpdatable() {
        return this == DRAFT;
    }

    public Boolean isStarted() {
        return this == ON_SALE;
    }
}
