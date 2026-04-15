package org.example.bai5ss8.validation.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.example.bai5ss8.validation.annotation.ValidTourCode;

import java.util.regex.Pattern;

public class TourCodeValidator implements ConstraintValidator<ValidTourCode, String> {

    private static final Pattern TOUR_CODE_PATTERN = Pattern.compile("^(VN|INT)_\\d{5}$");

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value == null || value.trim().isEmpty()) {
            return true;
        }
        return TOUR_CODE_PATTERN.matcher(value.trim()).matches();
    }
}
