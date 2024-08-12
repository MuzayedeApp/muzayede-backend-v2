package com.cengo.muzayedebackendv2.validation.asset;

import com.cengo.muzayedebackendv2.domain.entity.Artist;
import com.cengo.muzayedebackendv2.domain.entity.Lot;
import com.cengo.muzayedebackendv2.domain.entity.Product;
import com.cengo.muzayedebackendv2.domain.entity.enums.AssetDomainType;
import com.cengo.muzayedebackendv2.exception.message.ErrorMessage;
import com.cengo.muzayedebackendv2.validation.Validation;
import com.cengo.muzayedebackendv2.validation.ValidationContext;
import com.cengo.muzayedebackendv2.validation.ValidationStep;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class AssetSaveValidation implements Validation<AssetSaveValidation.Context> {

    @Override
    public void validate(Context context) {
        initialize()
                .linkWith(new ArtistValidationStep())
                .linkWith(new LotStateValidationStep())
                .linkWith(new ProductStateValidationStep())
                .linkWith(new ContextValidationStep())
                .validate(context);
    }

    private static class ArtistValidationStep extends ValidationStep<Context> {
        @Override
        public void validate(Context context) {
            var artist = context.getArtist();
            if (artist.isPresent()) context.setAssetDomainType(AssetDomainType.ARTIST_WORK);
            checkNext(context);
        }
    }

    private static class LotStateValidationStep extends ValidationStep<Context> {
        @Override
        public void validate(Context context) {
            var lot = context.getLot();
            if (lot.isPresent()) {
                checkCondition(lot.get().getState().isUpdatable(), ErrorMessage.ASSET_NOT_SAVED);
                context.setAssetDomainType(AssetDomainType.LOT_MEDIA);
            }
            checkNext(context);
        }
    }

    private static class ProductStateValidationStep extends ValidationStep<Context> {
        @Override
        public void validate(Context context) {
            var product = context.getProduct();
            if (product.isPresent()) {
                checkCondition(product.get().getState().isUpdatable(), ErrorMessage.ASSET_NOT_SAVED);
                context.setAssetDomainType(AssetDomainType.PRODUCT_MEDIA);
            }
            checkNext(context);
        }
    }

    private static class ContextValidationStep extends ValidationStep<Context> {
        @Override
        public void validate(Context context) {
            checkCondition(context.getAssetDomainType() != null, ErrorMessage.ITEM_NOT_FOUND);
            checkNext(context);
        }
    }

    @AllArgsConstructor
    @Getter
    public static class Context implements ValidationContext {
        Optional<Artist> artist;
        Optional<Lot> lot;
        Optional<Product> product;
        @Setter
        AssetDomainType assetDomainType;
    }
}
