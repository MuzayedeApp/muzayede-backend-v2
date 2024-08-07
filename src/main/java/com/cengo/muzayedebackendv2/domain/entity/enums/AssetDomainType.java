package com.cengo.muzayedebackendv2.domain.entity.enums;


import java.util.Arrays;

public enum AssetDomainType {
    ARTIST_PROFILE(AssetMimeType.IMAGE),
    ARTIST_WORK(AssetMimeType.IMAGE, AssetMimeType.VIDEO),
    LOT_COVER(AssetMimeType.IMAGE),
    LOT_MEDIA(AssetMimeType.IMAGE, AssetMimeType.VIDEO),
    AUCTION_COVER_IMAGE(AssetMimeType.IMAGE);

    private final AssetMimeType[] validMimes;

    AssetDomainType(AssetMimeType... validMimes) {
        this.validMimes = validMimes;
    }

    public Boolean isValid(AssetMimeType mimeType) {
        return Arrays.asList(validMimes).contains(mimeType);
    }
}
