package org.example.bai5ss8.validation.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.example.bai5ss8.dto.TourDto;
import org.example.bai5ss8.validation.annotation.ValidDateRange;

import java.time.LocalDate;

public class DateRangeValidator implements ConstraintValidator<ValidDateRange, TourDto> {

    @Override
    public boolean isValid(TourDto value, ConstraintValidatorContext context) {
        if (value == null) {
            return true;
        }

        LocalDate startDate = value.getStartDate();
        LocalDate endDate = value.getEndDate();
        if (startDate == null || endDate == null) {
            return true;
        }

        boolean valid = endDate.isAfter(startDate);
        if (!valid) {
            context.disableDefaultConstraintViolation();
            context.buildConstraintViolationWithTemplate(context.getDefaultConstraintMessageTemplate())
                    .addPropertyNode("endDate")
                    .addConstraintViolation();
        }
        return valid;
    }
}
