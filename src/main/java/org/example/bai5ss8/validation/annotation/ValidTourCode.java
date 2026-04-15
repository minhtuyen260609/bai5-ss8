package org.example.bai5ss8.validation.annotation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import org.example.bai5ss8.validation.validator.TourCodeValidator;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Documented
@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = TourCodeValidator.class)
public @interface ValidTourCode {

    String message() default "Ma tour phai theo dung dang VN_12345 hoac INT_12345.";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
