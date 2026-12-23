
package org.example.rest_api_devoir.model;

import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Embeddable
public class Location {

    @NotBlank
    @Size(min = 5, max = 100)
    private String street;

    @NotBlank
    @Size(min = 2, max = 30)
    private String city;

    @NotBlank
    @Size(min = 2, max = 30)
    private String state;

    @NotBlank
    @Size(min = 2, max = 30)
    private String country;

    @NotBlank
    private String timezone;

    // Constructeur vide obligatoire pour JPA
    public Location() {
    }

    // Getters et Setters
    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }
}