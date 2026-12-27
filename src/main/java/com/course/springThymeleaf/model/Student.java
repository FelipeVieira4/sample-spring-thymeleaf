package com.course.springThymeleaf.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class Student {

    @NotNull(message = "First name is required")
    @Size(min = 1, message = "First name is required")
    private String firstName = "";

    @NotNull(message = "Last name is required")
    @Size(min = 1, message = "Last name is required")
    private String lastName = "";
    
    private String country;

    private String favoriteLanguage;
    private String favoriteSystems;

    public Student() {        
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

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getFavoriteLanguage() {
        return favoriteLanguage;
    }

    public void setFavoriteLanguage(String favoriteLanguage) {
        this.favoriteLanguage = favoriteLanguage;
    }

    public String getFavoriteSystems() {
        return favoriteSystems;
    }

    public void setFavoriteSystems(String favoriteSystems) {
        this.favoriteSystems = favoriteSystems;
    }

    
}
