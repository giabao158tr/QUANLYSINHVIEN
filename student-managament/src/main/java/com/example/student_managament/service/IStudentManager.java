package com.example.student_managament.service;


import java.util.List;

import com.example.student_managament.model.Student;

public interface IStudentManager {
    boolean addStudent(Student student);
    boolean updateStudent(Student student);
    boolean deleteStudent(String studentCode);
    Student findStudent(String studentCode);
    void displayAllStudents();
    void displayStudentsByClass(String className);
    void displayStudentsByGpaRange(double minGpa, double maxGpa);
    void displayStatistics();
}