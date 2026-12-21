package com.example.sneakerdrops3.models;

public class Headquarters {

    private int headquartersId;
    private String city;
    private String state;
    private String country;

    // Default constructor
    public Headquarters() {
    }

    // Parameterized constructor
    public Headquarters(int headquartersId,
                        String city,
                        String state,
                        String country) {

        this.headquartersId = headquartersId;
        this.city = city;
        this.state = state;
        this.country = country;
    }

    // Getters and Setters

    public int getHeadquartersId() {
        return headquartersId;
    }

    public void setHeadquartersId(int headquartersId) {
        this.headquartersId = headquartersId;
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
}