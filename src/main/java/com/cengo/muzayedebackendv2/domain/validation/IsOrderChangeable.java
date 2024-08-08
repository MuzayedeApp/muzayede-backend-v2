package com.cengo.muzayedebackendv2.domain.validation;

import com.cengo.muzayedebackendv2.exception.BadRequestException;
import com.cengo.muzayedebackendv2.exception.message.ErrorMessage;
import com.cengo.muzayedebackendv2.repository.AssetRepository;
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

@Constraint(validatedBy = {IsOrderChangeable.Validator.class})
@Target({ ElementType.PARAMETER })
@Retention(RetentionPolicy.RUNTIME)
public @interface IsOrderChangeable {
    String message() default "";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

    class Validator implements ConstraintValidator<IsOrderChangeable, List<UUID>> {
        private final AssetRepository assetRepository;

        public Validator(AssetRepository assetRepository) {
            this.assetRepository = assetRepository;
        }

        @Override
        public boolean isValid(List<UUID> ids, ConstraintValidatorContext constraintValidatorContext) {
            var asset1 = assetRepository.findById(ids.get(0)).orElse(null);
            var asset2 = assetRepository.findById(ids.get(1)).orElse(null);
            if (asset1 != null && asset2 != null) {
                if (asset1.getId().equals(asset2.getId())) {
                    throw new BadRequestException(ErrorMessage.ASSET_ORDER_SAME_ID);
                }
                if (!asset1.getReferenceId().equals(asset2.getReferenceId()) || asset1.getDomainType() != asset2.getDomainType()){
                    throw new BadRequestException(ErrorMessage.ASSET_ORDER_NOT_CHANGED);
                }
            }
            return true;
        }
    }
}
