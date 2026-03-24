package com.example.student_managament.model;

import java.time.LocalDate;

public class Student extends Person {
    private String studentCode;
    private String className;
    private double gpa;
    private Address address;
    
    public Student() {
        super();
    }
    
    public Student(String id, String fullName, LocalDate dateOfBirth, 
                   String email, String phoneNumber, String studentCode, 
                   String className, double gpa, Address address) {
        super(id, fullName, dateOfBirth, email, phoneNumber);
        this.studentCode = studentCode;
        this.className = className;
        this.gpa = gpa;
        this.address = address;
    }
    
    // Getters and Setters
    public String getStudentCode() { return studentCode; }
    public void setStudentCode(String studentCode) { this.studentCode = studentCode; }
    
    public String getClassName() { return className; }
    public void setClassName(String className) { this.className = className; }
    
    public double getGpa() { return gpa; }
    public void setGpa(double gpa) { this.gpa = gpa; }
    
    public Address getAddress() { return address; }
    public void setAddress(Address address) { this.address = address; }
    
    @Override
    public void displayInfo() {
        System.out.println("=== Student Information ===");
        System.out.println("ID: " + id);
        System.out.println("Student Code: " + studentCode);
        System.out.println("Full Name: " + fullName);
        System.out.println("Date of Birth: " + dateOfBirth);
        System.out.println("Class: " + className);
        System.out.println("GPA: " + gpa);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phoneNumber);
        System.out.println("Address: " + address);
        System.out.println("===========================");
    }
    
    @Override
    public String toString() {
        return super.toString() + String.format(" | Code: %s | Class: %s | GPA: %.2f | Address: %s",
                studentCode, className, gpa, address);
    }
}