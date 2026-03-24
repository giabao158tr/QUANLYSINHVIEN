package com.example.student_managament.model;

import java.io.Serializable;

public class Address implements Serializable {
    private String street;
    private String ward;
    private String district;
    private String city;
    
    public Address() {}
    
    public Address(String street, String ward, String district, String city) {
        this.street = street;
        this.ward = ward;
        this.district = district;
        this.city = city;
    }
    
    // Getters and Setters
    public String getStreet() { return street; }
    public void setStreet(String street) { this.street = street; }
    
    public String getWard() { return ward; }
    public void setWard(String ward) { this.ward = ward; }
    
    public String getDistrict() { return district; }
    public void setDistrict(String district) { this.district = district; }
    
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    
    @Override
    public String toString() {
        return String.format("%s, %s, %s, %s", street, ward, district, city);
    }
}