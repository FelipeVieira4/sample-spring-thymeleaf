package com.course.springThymeleaf.model;

import com.course.springThymeleaf.validation.CourseCode;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Pattern;

public class Customer {

    @NotNull(message = "First name is required")
    @Size(min = 1, message = "First name is required")
    private String firstName = "";

    @NotNull(message = "Last name is required")
    @Size(min = 1, message = "Last name is required")
    private String lastName = "";

    @NotNull(message = "Postal code is required")
    @Pattern(regexp = "^[a-zA-Z0-9]{5}", message = "Postal code invalído!")
    private String postalCode = "";


    @NotNull(message="Free passes are required")
    @Min(value=0, message="Free passes ust be greater than or equal to zero")
    @Max(value=10, message="Free passes must be less than or equal to 10")
    private Integer freePasses;
    
    @NotNull(message="Course is required")
    @CourseCode(value = "ENG", message="Course don't start with ENG")
    private String course;

    public Customer() {        
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    public Integer getFreePasses() {
        return freePasses;
    }

    public void setFreePasses(Integer freePasses) {
        this.freePasses = freePasses;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }
}
