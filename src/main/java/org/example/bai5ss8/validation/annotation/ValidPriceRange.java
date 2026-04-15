package org.example.bai5ss8.validation.annotation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import org.example.bai5ss8.validation.validator.PriceRangeValidator;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Documented
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = PriceRangeValidator.class)
public @interface ValidPriceRange {

    String message() default "Gia tre em phai nho hon hoac bang gia nguoi lon.";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
