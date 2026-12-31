package com.example.demo.validation.validate;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class MobileNumberValidator
    implements ConstraintValidator<ValidMobileNumber, String> {

    @Override
    public void initialize(ValidMobileNumber annotation) {

        // Optional initialization
    }

    @Override
    public boolean isValid(
        String mobile,
        ConstraintValidatorContext context) {

        // Null and blank handling can be done by @NotBlank
        if (mobile == null || mobile.isBlank()) {
            return true;
        }

        // Indian mobile number validation
        return mobile.matches("^[6-9][0-9]{9}$");
    }
}
