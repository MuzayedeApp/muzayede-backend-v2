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
import java.util.UUID;

@IsUpdatable(IsUpdatable.EntityType.ASSET)
@Constraint(validatedBy = {IsDeletableAsset.Validator.class})
@Target({ ElementType.PARAMETER })
@Retention(RetentionPolicy.RUNTIME)
public @interface IsDeletableAsset {
    String message() default "";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

    class Validator implements ConstraintValidator<IsDeletableAsset, UUID> {
        private final AssetRepository assetRepository;

        public Validator(AssetRepository assetRepository) {
            this.assetRepository = assetRepository;
        }

        @Override
        public boolean isValid(UUID assetId, ConstraintValidatorContext constraintValidatorContext) {
            var asset = assetRepository.findById(assetId).orElse(null);
            if (asset != null && Boolean.FALSE.equals(asset.getDomainType().isDeletable())) {
                throw new BadRequestException(ErrorMessage.ASSET_NOT_DELETED);
            }
            return true;
        }
    }
}
