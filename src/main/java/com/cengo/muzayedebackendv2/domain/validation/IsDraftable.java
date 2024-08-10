package com.cengo.muzayedebackendv2.domain.validation;

import com.cengo.muzayedebackendv2.domain.entity.enums.AuctionState;
import com.cengo.muzayedebackendv2.exception.BadRequestException;
import com.cengo.muzayedebackendv2.exception.message.ErrorMessage;
import com.cengo.muzayedebackendv2.repository.AuctionRepository;
import jakarta.validation.Constraint;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.List;
import java.util.UUID;

@Constraint(validatedBy = IsDraftable.Validator.class)
@Target({ ElementType.PARAMETER })
@Retention(RetentionPolicy.RUNTIME)
public @interface IsDraftable {
    String message() default "";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

    class Validator implements ConstraintValidator<IsDraftable, UUID> {

        private final AuctionRepository auctionRepository;

        public Validator(AuctionRepository auctionRepository) {
            this.auctionRepository = auctionRepository;
        }

        @Override
        public boolean isValid(UUID auctionId, ConstraintValidatorContext constraintValidatorContext) {
            var auction = auctionRepository.findById(auctionId).orElse(null);
            if (auction != null && !List.of(AuctionState.DRAFT, AuctionState.READY).contains(auction.getState())){
                throw new BadRequestException(ErrorMessage.AUCTION_STARTED);
            }
            return true;
        }
    }
}
