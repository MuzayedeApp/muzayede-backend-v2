package com.cengo.muzayedebackendv2.domain.entity.enums;


import com.cengo.muzayedebackendv2.domain.entity.Artist;
import com.cengo.muzayedebackendv2.domain.entity.Auction;
import com.cengo.muzayedebackendv2.domain.entity.Lot;
import com.cengo.muzayedebackendv2.domain.entity.Product;
import com.cengo.muzayedebackendv2.domain.entity.base.BaseEntity;
import lombok.Getter;

import java.util.Arrays;

public enum AssetDomainType {
    ARTIST_PROFILE(Artist.class, false, AssetMimeType.IMAGE),
    ARTIST_WORK(Artist.class, true, AssetMimeType.IMAGE, AssetMimeType.VIDEO),
    LOT_COVER(Lot.class, false, AssetMimeType.IMAGE),
    LOT_MEDIA(Lot.class, true, AssetMimeType.IMAGE, AssetMimeType.VIDEO),
    PRODUCT_COVER(Product.class, false, AssetMimeType.IMAGE),
    PRODUCT_MEDIA(Product.class, true, AssetMimeType.IMAGE, AssetMimeType.VIDEO),
    AUCTION_COVER_IMAGE(Auction.class, false, AssetMimeType.IMAGE);

    @Getter
    private final Class<? extends BaseEntity> referenceEntityType;
    private final Boolean deletable;
    private final AssetMimeType[] validMimes;

    AssetDomainType(Class<? extends BaseEntity> referenceEntityType, Boolean deletable, AssetMimeType... validMimes) {
        this.referenceEntityType = referenceEntityType;
        this.deletable = deletable;
        this.validMimes = validMimes;
    }

    public Boolean isValid(AssetMimeType mimeType) {
        return Arrays.asList(validMimes).contains(mimeType);
    }

    public Boolean isDeletable() {
        return deletable;
    }

}
