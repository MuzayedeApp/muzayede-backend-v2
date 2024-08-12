package com.cengo.muzayedebackendv2.validation.lot;

import com.cengo.muzayedebackendv2.domain.entity.Auction;
import com.cengo.muzayedebackendv2.exception.message.ErrorMessage;
import com.cengo.muzayedebackendv2.validation.Validation;
import com.cengo.muzayedebackendv2.validation.ValidationContext;
import com.cengo.muzayedebackendv2.validation.ValidationStep;
import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.stereotype.Component;

@Component
public class LotSaveValidation implements Validation<LotSaveValidation.Context> {


    @Override
    public void validate(Context context) {
        initialize()
                .linkWith(new AuctionStateValidationStep())
                .validate(context);
    }

    private static class AuctionStateValidationStep extends ValidationStep<Context> {
        @Override
        public void validate(Context context) {
            checkCondition(context.getAuction().getState().isUpdatable(), ErrorMessage.AUCTION_NOT_UPDATED);
            checkNext(context);
        }
    }

    @AllArgsConstructor
    @Getter
    public static class Context implements ValidationContext {
        Auction auction;
    }
}
