package com.cengo.muzayedebackendv2.service.validation;

import com.cengo.muzayedebackendv2.repository.UserRepository;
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

@Constraint(validatedBy = UniquePhone.Validator.class)
@Target({ ElementType.FIELD })
@Retention(RetentionPolicy.RUNTIME)
public @interface UniquePhone {
    String message() default "Bu telefon numarası ile ilişkili bir hesap zaten var!";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

    class Validator implements ConstraintValidator<UniquePhone, String> {
        @PersistenceContext
        private EntityManager entityManager;
        private final UserRepository userRepository;

        public Validator(UserRepository userRepository) {
            this.userRepository = userRepository;
        }

        @Override
        public boolean isValid(String phone, ConstraintValidatorContext constraintValidatorContext) {
            entityManager.setFlushMode(FlushModeType.COMMIT);
            var validation = !userRepository.existsByPhone(phone);
            entityManager.setFlushMode(FlushModeType.AUTO);

            return validation;
        }
    }
}
