package com.cengo.muzayedebackendv2.validation.annotation;

import com.cengo.muzayedebackendv2.domain.entity.Watchlist;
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

@Constraint(validatedBy = UniqueLotAndUserId.Validator.class)
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
public @interface UniqueLotAndUserId {
    String message() default "Bu ürünü zaten favorilerinize eklediniz.";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

    class Validator implements ConstraintValidator<UniqueLotAndUserId, Watchlist> {
        @PersistenceContext
        private EntityManager entityManager;

        @Override
        public boolean isValid(Watchlist watchlist, ConstraintValidatorContext constraintValidatorContext) {
            entityManager.setFlushMode(FlushModeType.COMMIT);
            var result = isLotIdAndUserIdDuplicate(watchlist);
            entityManager.setFlushMode(FlushModeType.AUTO);

            return result;
        }

        private boolean isLotIdAndUserIdDuplicate(Watchlist watchlist) {
            var query = entityManager.createQuery("SELECT count(w) FROM Watchlist w WHERE w.lotId = :lotId and w.userId = :userId");
            query.setParameter("lotId", watchlist.getLotId());
            query.setParameter("userId", watchlist.getUserId());
            return ((long) query.getSingleResult()) > 0;
        }
    }
}
