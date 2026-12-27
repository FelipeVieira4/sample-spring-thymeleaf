package com.course.springThymeleaf.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class CourseCodeConstraintValidator implements ConstraintValidator<CourseCode, String>{
    private String coursePrefix;

    @Override
    public void initialize(CourseCode theCourseCode) {
        coursePrefix = theCourseCode.value();
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if (value!=null) {
            return value.startsWith(coursePrefix);
        }
        
        return true;    // considerado boa prática validações de nulo devem ser feitas via @NotNull e @NotBlank
    }


}
