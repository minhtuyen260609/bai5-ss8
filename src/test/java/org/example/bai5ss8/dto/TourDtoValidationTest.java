package org.example.bai5ss8.dto;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TourDtoValidationTest {

    private static ValidatorFactory validatorFactory;
    private static Validator validator;

    @BeforeAll
    static void setUp() {
        validatorFactory = Validation.buildDefaultValidatorFactory();
        validator = validatorFactory.getValidator();
    }

    @AfterAll
    static void tearDown() {
        validatorFactory.close();
    }

    @Test
    void shouldRejectInvalidTourCode() {
        TourDto tourDto = validTour();
        tourDto.setTourCode("INVALID_01");

        Set<ConstraintViolation<TourDto>> violations = validator.validate(tourDto);

        assertTrue(hasViolationOn("tourCode", violations));
    }

    @Test
    void shouldRejectChildPriceHigherThanAdultPrice() {
        TourDto tourDto = validTour();
        tourDto.setChildPrice(new BigDecimal("2500000"));

        Set<ConstraintViolation<TourDto>> violations = validator.validate(tourDto);

        assertTrue(hasViolationOn("childPrice", violations));
    }

    @Test
    void shouldRejectEndDateBeforeStartDate() {
        TourDto tourDto = validTour();
        tourDto.setEndDate(tourDto.getStartDate().minusDays(1));

        Set<ConstraintViolation<TourDto>> violations = validator.validate(tourDto);

        assertTrue(hasViolationOn("endDate", violations));
    }

    @Test
    void shouldAcceptValidTour() {
        Set<ConstraintViolation<TourDto>> violations = validator.validate(validTour());

        assertFalse(violations.iterator().hasNext());
    }

    private static TourDto validTour() {
        TourDto tourDto = new TourDto();
        tourDto.setTourCode("VN_12345");
        tourDto.setAdultPrice(new BigDecimal("1500000"));
        tourDto.setChildPrice(new BigDecimal("900000"));
        tourDto.setStartDate(LocalDate.now().plusDays(2));
        tourDto.setEndDate(LocalDate.now().plusDays(5));
        return tourDto;
    }

    private boolean hasViolationOn(String property, Set<ConstraintViolation<TourDto>> violations) {
        return violations.stream()
                .anyMatch(violation -> property.equals(violation.getPropertyPath().toString()));
    }
}
