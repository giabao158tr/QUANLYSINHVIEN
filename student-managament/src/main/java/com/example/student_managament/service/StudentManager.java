package com.example.student_managament.service;

import com.example.student_managament.dao.*;
import com.example.student_managament.model.*;
import java.util.List;

public class StudentManager implements IStudentManager {
    private IStudentDAO studentDAO;
    
    public StudentManager() {
        this.studentDAO = new StudentDAO();
    }
    
    @Override
    public boolean addStudent(Student student) {
        if (studentDAO.isStudentExists(student.getStudentCode())) {
            System.out.println("Student code already exists!");
            return false;
        }
        
        if (student.getGpa() < 0 || student.getGpa() > 10) {
            System.out.println("Invalid GPA! GPA must be between 0 and 10.");
            return false;
        }
        
        boolean result = studentDAO.addStudent(student);
        if (result) {
            System.out.println("Student added successfully!");
        } else {
            System.out.println("Failed to add student!");
        }
        return result;
    }
    
    @Override
    public boolean updateStudent(Student student) {
        if (!studentDAO.isStudentExists(student.getStudentCode())) {
            System.out.println("Student not found!");
            return false;
        }
        
        boolean result = studentDAO.updateStudent(student);
        if (result) {
            System.out.println("Student updated successfully!");
        } else {
            System.out.println("Failed to update student!");
        }
        return result;
    }
    
    @Override
    public boolean deleteStudent(String studentCode) {
        if (!studentDAO.isStudentExists(studentCode)) {
            System.out.println("Student not found!");
            return false;
        }
        
        boolean result = studentDAO.deleteStudent(studentCode);
        if (result) {
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Failed to delete student!");
        }
        return result;
    }
    
    @Override
    public Student findStudent(String studentCode) {
        Student student = studentDAO.findStudentByCode(studentCode);
        if (student == null) {
            System.out.println("Student not found!");
        }
        return student;
    }
    
    @Override
    public void displayAllStudents() {
        List<Student> students = studentDAO.findAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students found!");
            return;
        }
        
        System.out.println("\n=== All Students ===");
        for (Student student : students) {
            student.displayInfo();
            System.out.println();
        }
        System.out.println("Total: " + students.size() + " students");
    }
    
    @Override
    public void displayStudentsByClass(String className) {
        List<Student> students = studentDAO.findStudentsByClass(className);
        if (students.isEmpty()) {
            System.out.println("No students found in class: " + className);
            return;
        }
        
        System.out.println("\n=== Students in Class " + className + " ===");
        for (Student student : students) {
            student.displayInfo();
            System.out.println();
        }
        System.out.println("Total: " + students.size() + " students");
    }
    
    @Override
    public void displayStudentsByGpaRange(double minGpa, double maxGpa) {
        List<Student> students = studentDAO.findStudentsByGpaRange(minGpa, maxGpa);
        if (students.isEmpty()) {
            System.out.println("No students found with GPA between " + minGpa + " and " + maxGpa);
            return;
        }
        
        System.out.println("\n=== Students with GPA between " + minGpa + " and " + maxGpa + " ===");
        for (Student student : students) {
            student.displayInfo();
            System.out.println();
        }
        System.out.println("Total: " + students.size() + " students");
    }
    
    @Override
    public void displayStatistics() {
        List<Student> students = studentDAO.findAllStudents();
        if (students.isEmpty()) {
            System.out.println("No data available!");
            return;
        }
        
        int total = students.size();
        double averageGpa = students.stream()
                .mapToDouble(Student::getGpa)
                .average()
                .orElse(0.0);
        
        long excellent = students.stream()
                .filter(s -> s.getGpa() >= 8.5)
                .count();
        long good = students.stream()
                .filter(s -> s.getGpa() >= 7.0 && s.getGpa() < 8.5)
                .count();
        long average = students.stream()
                .filter(s -> s.getGpa() >= 5.0 && s.getGpa() < 7.0)
                .count();
        long poor = students.stream()
                .filter(s -> s.getGpa() < 5.0)
                .count();
        
        System.out.println("\n=== Statistics ===");
        System.out.println("Total Students: " + total);
        System.out.println("Average GPA: " + String.format("%.2f", averageGpa));
        System.out.println("Excellent (>= 8.5): " + excellent);
        System.out.println("Good (7.0 - 8.4): " + good);
        System.out.println("Average (5.0 - 6.9): " + average);
        System.out.println("Poor (< 5.0): " + poor);
    }
}