package com.example.student_managament.dao;

import com.example.student_managament.model.*;
import java.util.List;

public interface IStudentDAO {
    boolean addStudent(Student student);
    boolean updateStudent(Student student);
    boolean deleteStudent(String studentCode);
    Student findStudentByCode(String studentCode);
    List<Student> findAllStudents();
    List<Student> findStudentsByClass(String className);
    List<Student> findStudentsByGpaRange(double minGpa, double maxGpa);
    boolean isStudentExists(String studentCode);
    int getTotalStudents();
}