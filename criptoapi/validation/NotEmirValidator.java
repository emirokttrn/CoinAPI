package com.emir.criptoapi.validation;

import com.emir.criptoapi.annotation.NotEmir;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class NotEmirValidator implements ConstraintValidator<NotEmir, String> {
    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null || value.isBlank()) {
            return true;
        }
        return !value.equalsIgnoreCase("emir");
    }
}