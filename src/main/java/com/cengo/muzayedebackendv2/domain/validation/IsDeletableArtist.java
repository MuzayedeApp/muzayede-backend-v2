package com.cengo.muzayedebackendv2.domain.validation;

import com.cengo.muzayedebackendv2.domain.entity.Lot;
import com.cengo.muzayedebackendv2.exception.BadRequestException;
import com.cengo.muzayedebackendv2.exception.message.ErrorMessage;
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


@Constraint(validatedBy = {IsDeletableArtist.Validator.class})
@Target({ ElementType.PARAMETER })
@Retention(RetentionPolicy.RUNTIME)
public @interface IsDeletableArtist {
    String message() default "";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

    class Validator implements ConstraintValidator<IsDeletableArtist, UUID> {
        private final LotRepository lotRepository;

        public Validator(LotRepository lotRepository) {
            this.lotRepository = lotRepository;
        }

        @Override
        public boolean isValid(UUID artistId, ConstraintValidatorContext constraintValidatorContext) {
            var lots = lotRepository.findAllByArtistId(artistId);
            if (lots.stream().map(Lot::getState).anyMatch(state -> !state.isUpdatable())) {
                throw new BadRequestException(ErrorMessage.ARTIST_NOT_DELETED);
            }
            return true;
        }
    }
}
