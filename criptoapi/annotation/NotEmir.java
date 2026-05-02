package com.emir.criptoapi.annotation;

import com.emir.criptoapi.validation.NotEmirValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = NotEmirValidator.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface NotEmir {
    String message() default "Bu isim kullanilamaz";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}