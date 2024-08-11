package com.cengo.muzayedebackendv2.domain.validation;

import com.cengo.muzayedebackendv2.domain.entity.Auction;
import com.cengo.muzayedebackendv2.domain.entity.Lot;
import com.cengo.muzayedebackendv2.exception.BadRequestException;
import com.cengo.muzayedebackendv2.exception.message.ErrorMessage;
import com.cengo.muzayedebackendv2.repository.AssetRepository;
import com.cengo.muzayedebackendv2.repository.AuctionRepository;
import com.cengo.muzayedebackendv2.repository.LotRepository;
import com.cengo.muzayedebackendv2.repository.ProductRepository;
import jakarta.validation.*;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.UUID;

@Constraint(validatedBy = {IsUpdatable.ValidatorFactory.class})
@Target({ElementType.ANNOTATION_TYPE, ElementType.PARAMETER , ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface IsUpdatable {
    String message() default "";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

    EntityType value();

    enum EntityType {
        AUCTION(AuctionValidator.class),
        LOT(LotValidator.class),
        ASSET(AssetValidator.class),
        ASSET_REFERENCE(AssetReferenceValidator.class),
        PRODUCT(ProductValidator.class);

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
            var validatorClass = constraintAnnotation.value().validatorClass;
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

    @Component
    class LotValidator implements ConstraintValidator<IsUpdatable, UUID> {
        private final LotRepository lotRepository;

        public LotValidator(LotRepository lotRepository) {
            this.lotRepository = lotRepository;
        }

        @Override
        public boolean isValid(UUID uuid, ConstraintValidatorContext constraintValidatorContext) {
            var lot = lotRepository.findById(uuid).orElse(null);
            if (lot != null && Boolean.FALSE.equals(lot.getState().isUpdatable())) {
                throw new BadRequestException(ErrorMessage.LOT_NOT_UPDATED);
            }
            return true;
        }
    }

    @Component
    class AssetValidator implements ConstraintValidator<IsUpdatable, UUID> {
        private final AssetRepository assetRepository;
        private final AuctionRepository auctionRepository;
        private final LotRepository lotRepository;


        public AssetValidator(AssetRepository assetRepository, AuctionRepository auctionRepository, LotRepository lotRepository) {
            this.assetRepository = assetRepository;
            this.auctionRepository = auctionRepository;
            this.lotRepository = lotRepository;
        }

        @Override
        public boolean isValid(UUID assetId, ConstraintValidatorContext constraintValidatorContext) {
            var asset = assetRepository.findById(assetId).orElse(null);
            if (asset != null) {
                var referenceId = asset.getReferenceId();
                var referenceEntityType = asset.getDomainType().getReferenceEntityType();
                if (referenceEntityType == Auction.class){
                    var auction = auctionRepository.findById(referenceId).orElse(null);
                    if (auction != null && Boolean.FALSE.equals(auction.getState().isUpdatable())) {
                        throw new BadRequestException(ErrorMessage.ASSET_NOT_UPDATED);
                    }
                }

                if (referenceEntityType == Lot.class){
                    var lot = lotRepository.findById(referenceId).orElse(null);
                    if (lot != null && Boolean.FALSE.equals(lot.getState().isUpdatable())) {
                        throw new BadRequestException(ErrorMessage.ASSET_NOT_UPDATED);
                    }
                }
            }
            return true;
        }
    }

    @Component
    class AssetReferenceValidator implements ConstraintValidator<IsUpdatable, UUID> {
        private final AuctionRepository auctionRepository;
        private final LotRepository lotRepository;


        public AssetReferenceValidator(AuctionRepository auctionRepository, LotRepository lotRepository) {
            this.auctionRepository = auctionRepository;
            this.lotRepository = lotRepository;
        }

        @Override
        public boolean isValid(UUID referenceId, ConstraintValidatorContext constraintValidatorContext) {
            var auction = auctionRepository.findById(referenceId).orElse(null);
            if (auction != null && Boolean.FALSE.equals(auction.getState().isUpdatable())) {
                throw new BadRequestException(ErrorMessage.ASSET_NOT_UPDATED);
            }

            var lot = lotRepository.findById(referenceId).orElse(null);
            if (lot != null && Boolean.FALSE.equals(lot.getState().isUpdatable())) {
                throw new BadRequestException(ErrorMessage.ASSET_NOT_UPDATED);
            }

            return true;
        }
    }

    @Component
    class ProductValidator implements ConstraintValidator<IsUpdatable, UUID> {
        private final ProductRepository productRepository;

        public ProductValidator(ProductRepository productRepository) {
            this.productRepository = productRepository;
        }

        @Override
        public boolean isValid(UUID uuid, ConstraintValidatorContext constraintValidatorContext) {
            var product = productRepository.findById(uuid).orElse(null);
            if (product != null && Boolean.FALSE.equals(product.getState().isUpdatable())) {
                throw new BadRequestException(ErrorMessage.PRODUCT_NOT_UPDATED);
            }
            return true;
        }
    }
}
