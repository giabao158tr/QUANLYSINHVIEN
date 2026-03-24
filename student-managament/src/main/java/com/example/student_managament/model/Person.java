package com.example.student_managament.model;

import java.io.Serializable;
import java.time.LocalDate;

public abstract class Person implements Serializable {
    protected String id;
    protected String fullName;
    protected LocalDate dateOfBirth;
    protected String email;
    protected String phoneNumber;
    
    public Person() {}
    
    public Person(String id, String fullName, LocalDate dateOfBirth, String email, String phoneNumber) {
        this.id = id;
        this.fullName = fullName;
        this.dateOfBirth = dateOfBirth;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }
    
    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    
    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    
    // Abstract method
    public abstract void displayInfo();
    
    @Override
    public String toString() {
        return String.format("ID: %s | Name: %s | DOB: %s | Email: %s | Phone: %s",
                id, fullName, dateOfBirth, email, phoneNumber);
    }
}