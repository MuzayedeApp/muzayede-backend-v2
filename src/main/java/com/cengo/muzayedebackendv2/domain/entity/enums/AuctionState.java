package com.cengo.muzayedebackendv2.domain.entity.enums;

public enum AuctionState {
    DRAFT(true),
    READY(false),
    STARTED(false),
    COMPLETED(false);

    private final Boolean deletable;

    AuctionState(Boolean deletable) {
        this.deletable = deletable;
    }

    public Boolean isDeletable() {
        return deletable;
    }
}
