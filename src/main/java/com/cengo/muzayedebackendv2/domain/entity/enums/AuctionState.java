package com.cengo.muzayedebackendv2.domain.entity.enums;

public enum AuctionState {
    DRAFT(true),
    READY(false),
    STARTED(false),
    COMPLETED(false);

    private final Boolean updatable;

    AuctionState(Boolean updatable) {
        this.updatable = updatable;
    }

    public Boolean isUpdatable() {
        return updatable;
    }
}
