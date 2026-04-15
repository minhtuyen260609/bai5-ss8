package org.example.bai5ss8.validation.annotation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import org.example.bai5ss8.validation.validator.DateRangeValidator;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Documented
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = DateRangeValidator.class)
public @interface ValidDateRange {

    String message() default "Ngay ket thuc phai sau ngay khoi hanh.";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
