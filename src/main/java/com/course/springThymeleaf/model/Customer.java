package com.course.springThymeleaf.model;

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
}
