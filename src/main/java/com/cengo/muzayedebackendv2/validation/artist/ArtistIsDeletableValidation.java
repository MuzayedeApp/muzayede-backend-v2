package com.cengo.muzayedebackendv2.validation.artist;

import com.cengo.muzayedebackendv2.domain.entity.Lot;
import com.cengo.muzayedebackendv2.domain.entity.Product;
import com.cengo.muzayedebackendv2.domain.entity.enums.LotState;
import com.cengo.muzayedebackendv2.domain.entity.enums.ProductState;
import com.cengo.muzayedebackendv2.exception.message.ErrorMessage;
import com.cengo.muzayedebackendv2.validation.Validation;
import com.cengo.muzayedebackendv2.validation.ValidationContext;
import com.cengo.muzayedebackendv2.validation.ValidationStep;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ArtistIsDeletableValidation implements Validation<ArtistIsDeletableValidation.Context> {

    @Override
    public void validate(Context context) {
        initialize()
                .linkWith(new LotStateValidationStep())
                .linkWith(new ProductStateValidationStep())
                .validate(context);
    }

    private static class LotStateValidationStep extends ValidationStep<Context> {
        @Override
        public void validate(Context context) {
            var lots = context.getLots();
            checkCondition(lots.isEmpty() || lots.stream().map(Lot::getState).allMatch(LotState::isUpdatable), ErrorMessage.ARTIST_NOT_DELETED);
            checkNext(context);
        }
    }

    private static class ProductStateValidationStep extends ValidationStep<Context> {
        @Override
        public void validate(Context context) {
            var products = context.getProducts();
            checkCondition(products.isEmpty() || products.stream().map(Product::getState).allMatch(ProductState::isUpdatable), ErrorMessage.ARTIST_NOT_DELETED);
            checkNext(context);
        }
    }

    @AllArgsConstructor
    @Getter
    public static class Context implements ValidationContext {
        List<Lot> lots;
        List<Product> products;
    }
}
