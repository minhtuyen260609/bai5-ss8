package org.example.bai5ss8.validation.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.example.bai5ss8.dto.TourDto;
import org.example.bai5ss8.validation.annotation.ValidPriceRange;

import java.math.BigDecimal;

public class PriceRangeValidator implements ConstraintValidator<ValidPriceRange, TourDto> {

    @Override
    public boolean isValid(TourDto value, ConstraintValidatorContext context) {
        if (value == null) {
            return true;
        }

        BigDecimal adultPrice = value.getAdultPrice();
        BigDecimal childPrice = value.getChildPrice();
        if (adultPrice == null || childPrice == null) {
            return true;
        }

        boolean valid = childPrice.compareTo(adultPrice) <= 0;
        if (!valid) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate(context.getDefaultConstraintMessageTemplate())
                    .addPropertyNode("childPrice")
                    .addConstraintViolation();
        }
        return valid;
    }
}
