package com.cengo.muzayedebackendv2.domain.validation;

import com.cengo.muzayedebackendv2.exception.BadRequestException;
import com.cengo.muzayedebackendv2.exception.message.ErrorMessage;
import com.cengo.muzayedebackendv2.repository.AuctionRepository;
import com.cengo.muzayedebackendv2.repository.LotRepository;
import jakarta.validation.Constraint;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.UUID;

@Constraint(validatedBy = {IsUpdatable.Validator.class})
@Target({ ElementType.PARAMETER })
@Retention(RetentionPolicy.RUNTIME)
public @interface IsUpdatable {
    String message() default "guncellenemez!";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

    class Validator implements ConstraintValidator<IsUpdatable, UUID> {

        private final AuctionRepository auctionRepository;
        private final LotRepository lotRepository;

        public Validator(AuctionRepository auctionRepository, LotRepository lotRepository) {
            this.auctionRepository = auctionRepository;
            this.lotRepository = lotRepository;
        }

        @Override
        public boolean isValid(UUID id, ConstraintValidatorContext constraintValidatorContext) {
            if (!isAuctionValid(id)) throw new BadRequestException(ErrorMessage.AUCTION_NOT_UPDATED);
            if (!isLotValid(id)) throw new BadRequestException(ErrorMessage.LOT_NOT_UPDATED);
            return true;
        }

        private boolean isAuctionValid(UUID id) {
            var auction = auctionRepository.findById(id).orElse(null);
            return auction != null && auction.getState().isUpdatable();
        }

        private boolean isLotValid(UUID id) {
            var lot = lotRepository.findById(id).orElse(null);
            return lot != null && lot.getState().isUpdatable();
        }

    }
}
