package com.cengo.muzayedebackendv2.domain.validation;


import com.cengo.muzayedebackendv2.domain.entity.Lot;
import com.cengo.muzayedebackendv2.domain.entity.Product;
import com.cengo.muzayedebackendv2.repository.ArtistRepository;
import com.cengo.muzayedebackendv2.repository.AuctionRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.FlushModeType;
import jakarta.persistence.PersistenceContext;
import jakarta.validation.Constraint;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.UUID;

@Constraint(validatedBy = {ValidGivenId.LotValidator.class, ValidGivenId.ProductValidator.class})
@Target({ ElementType.TYPE })
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidGivenId {
    String message() default "Verilen id ile eşleşen kayıt bulunamadı!";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};


    class LotValidator implements ConstraintValidator<ValidGivenId, Lot> {
        @PersistenceContext
        private EntityManager entityManager;
        private final AuctionRepository auctionRepository;
        private final ArtistRepository artistRepository;

        public LotValidator(AuctionRepository auctionRepository, ArtistRepository artistRepository) {
            this.auctionRepository = auctionRepository;
            this.artistRepository = artistRepository;
        }

        @Override
        public boolean isValid(Lot lot, ConstraintValidatorContext constraintValidatorContext) {
            UUID artistId = lot.getArtistId();
            UUID auctionId = lot.getAuctionId();

            entityManager.setFlushMode(FlushModeType.COMMIT);
            var auction = auctionRepository.existsById(auctionId);
            var artist = artistRepository.existsById(artistId);
            entityManager.setFlushMode(FlushModeType.AUTO);

            return auction && artist;
        }
    }

    class ProductValidator implements ConstraintValidator<ValidGivenId, Product> {
        @PersistenceContext
        private EntityManager entityManager;
        private final ArtistRepository artistRepository;

        public ProductValidator(ArtistRepository artistRepository) {
            this.artistRepository = artistRepository;
        }

        @Override
        public boolean isValid(Product product, ConstraintValidatorContext constraintValidatorContext) {
            UUID artistId = product.getArtistId();

            entityManager.setFlushMode(FlushModeType.COMMIT);
            var artist = artistRepository.existsById(artistId);
            entityManager.setFlushMode(FlushModeType.AUTO);

            return artist;
        }
    }
}
