package com.cengo.muzayedebackendv2.domain.validation;

import com.cengo.muzayedebackendv2.exception.BadRequestException;
import com.cengo.muzayedebackendv2.exception.message.ErrorMessage;
import com.cengo.muzayedebackendv2.repository.AuctionRepository;
import jakarta.validation.*;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.UUID;

@Constraint(validatedBy = {IsUpdatable.ValidatorFactory.class})
@Target({ ElementType.PARAMETER })
@Retention(RetentionPolicy.RUNTIME)
public @interface IsUpdatable {
    String message() default "";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

    EntityType entity();

    enum EntityType {
        AUCTION(AuctionValidator.class);

        private final Class<? extends ConstraintValidator<IsUpdatable, UUID>> validatorClass;

        EntityType(Class<? extends ConstraintValidator<IsUpdatable, UUID>> validatorClass) {
            this.validatorClass = validatorClass;
        }
    }

    class ValidatorFactory implements ConstraintValidator<IsUpdatable, UUID> {
        private ConstraintValidator<IsUpdatable, UUID> validator;
        private final ApplicationContext applicationContext;

        public ValidatorFactory(ApplicationContext applicationContext) {
            this.applicationContext = applicationContext;
        }

        @Override
        public void initialize(IsUpdatable constraintAnnotation) {
            var validatorClass = constraintAnnotation.entity().validatorClass;
            validator = applicationContext.getBean(validatorClass);
        }

        @Override
        public boolean isValid(UUID id, ConstraintValidatorContext constraintValidatorContext) {
            return validator.isValid(id, constraintValidatorContext);
        }
    }

    @Component
    class AuctionValidator implements ConstraintValidator<IsUpdatable, UUID> {

        private final AuctionRepository auctionRepository;

        public AuctionValidator(AuctionRepository auctionRepository) {
            this.auctionRepository = auctionRepository;
        }

        @Override
        public boolean isValid(UUID auctionId, ConstraintValidatorContext constraintValidatorContext) {
            var auction = auctionRepository.findById(auctionId).orElse(null);
            if (auction != null && Boolean.FALSE.equals(auction.getState().isUpdatable())) {
                throw new BadRequestException(ErrorMessage.AUCTION_NOT_UPDATED);
            }
            return true;
        }
    }
}
