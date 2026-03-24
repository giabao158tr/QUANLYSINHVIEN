package com.example.student_managament.dao;

import com.example.student_managament.service.*;
import com.example.student_managament.model.*;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import com.example.student_managament.service.DatabaseConnection;

public class StudentDAO implements IStudentDAO {
    
    @Override
    public boolean addStudent(Student student) {
        String sql = "INSERT INTO students (id, student_code, full_name, date_of_birth, " +
                     "email, phone_number, class_name, gpa, street, ward, district, city) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try (PreparedStatement pstmt = DatabaseConnection.getConnection().prepareStatement(sql)) {
            pstmt.setString(1, student.getId());
            pstmt.setString(2, student.getStudentCode());
            pstmt.setString(3, student.getFullName());
            pstmt.setDate(4, Date.valueOf(student.getDateOfBirth()));
            pstmt.setString(5, student.getEmail());
            pstmt.setString(6, student.getPhoneNumber());
            pstmt.setString(7, student.getClassName());
            pstmt.setDouble(8, student.getGpa());
            pstmt.setString(9, student.getAddress().getStreet());
            pstmt.setString(10, student.getAddress().getWard());
            pstmt.setString(11, student.getAddress().getDistrict());
            pstmt.setString(12, student.getAddress().getCity());
            
            int result = pstmt.executeUpdate();
            return result > 0;
        } catch (SQLException e) {
            System.out.println("Lỗi khi thêm sinh viên: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public boolean updateStudent(Student student) {
        String sql = "UPDATE students SET full_name=?, date_of_birth=?, email=?, " +
                     "phone_number=?, class_name=?, gpa=?, street=?, ward=?, " +
                     "district=?, city=? WHERE student_code=?";
        
        try (PreparedStatement pstmt = DatabaseConnection.getConnection().prepareStatement(sql)) {
            pstmt.setString(1, student.getFullName());
            pstmt.setDate(2, Date.valueOf(student.getDateOfBirth()));
            pstmt.setString(3, student.getEmail());
            pstmt.setString(4, student.getPhoneNumber());
            pstmt.setString(5, student.getClassName());
            pstmt.setDouble(6, student.getGpa());
            pstmt.setString(7, student.getAddress().getStreet());
            pstmt.setString(8, student.getAddress().getWard());
            pstmt.setString(9, student.getAddress().getDistrict());
            pstmt.setString(10, student.getAddress().getCity());
            pstmt.setString(11, student.getStudentCode());
            
            int result = pstmt.executeUpdate();
            return result > 0;
        } catch (SQLException e) {
            System.out.println("Lỗi khi cập nhật sinh viên: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public boolean deleteStudent(String studentCode) {
        String sql = "DELETE FROM students WHERE student_code=?";
        
        try (PreparedStatement pstmt = DatabaseConnection.getConnection().prepareStatement(sql)) {
            pstmt.setString(1, studentCode);
            int result = pstmt.executeUpdate();
            return result > 0;
        } catch (SQLException e) {
            System.out.println("Lỗi khi xóa sinh viên: " + e.getMessage());
            return false;
        }
    }
    
    @Override
    public Student findStudentByCode(String studentCode) {
        String sql = "SELECT * FROM students WHERE student_code=?";
        
        try (PreparedStatement pstmt = DatabaseConnection.getConnection().prepareStatement(sql)) {
            pstmt.setString(1, studentCode);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return mapResultSetToStudent(rs);
            }
        } catch (SQLException e) {
            System.out.println("Lỗi khi tìm sinh viên: " + e.getMessage());
        }
        return null;
    }
    
    @Override
    public List<Student> findAllStudents() {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students ORDER BY student_code";
        
        try (Statement stmt = DatabaseConnection.getConnection().createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                students.add(mapResultSetToStudent(rs));
            }
        } catch (SQLException e) {
            System.out.println("Lỗi khi lấy danh sách sinh viên: " + e.getMessage());
        }
        return students;
    }
    
    @Override
    public List<Student> findStudentsByClass(String className) {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students WHERE class_name=?";
        
        try (PreparedStatement pstmt = DatabaseConnection.getConnection().prepareStatement(sql)) {
            pstmt.setString(1, className);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                students.add(mapResultSetToStudent(rs));
            }
        } catch (SQLException e) {
            System.out.println("Lỗi khi tìm sinh viên theo lớp: " + e.getMessage());
        }
        return students;
    }
    
    @Override
    public List<Student> findStudentsByGpaRange(double minGpa, double maxGpa) {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students WHERE gpa BETWEEN ? AND ? ORDER BY gpa DESC";
        
        try (PreparedStatement pstmt = DatabaseConnection.getConnection().prepareStatement(sql)) {
            pstmt.setDouble(1, minGpa);
            pstmt.setDouble(2, maxGpa);
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                students.add(mapResultSetToStudent(rs));
            }
        } catch (SQLException e) {
            System.out.println("Lỗi khi tìm sinh viên theo GPA: " + e.getMessage());
        }
        return students;
    }
    
    @Override
    public boolean isStudentExists(String studentCode) {
        String sql = "SELECT COUNT(*) FROM students WHERE student_code=?";
        
        try (PreparedStatement pstmt = DatabaseConnection.getConnection().prepareStatement(sql)) {
            pstmt.setString(1, studentCode);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.out.println("Lỗi khi kiểm tra sinh viên: " + e.getMessage());
        }
        return false;
    }
    
    @Override
    public int getTotalStudents() {
        String sql = "SELECT COUNT(*) FROM students";
        
        try (Statement stmt = DatabaseConnection.getConnection().createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            System.out.println("Lỗi khi đếm tổng số sinh viên: " + e.getMessage());
        }
        return 0;
    }
    
    private Student mapResultSetToStudent(ResultSet rs) throws SQLException {
        Address address = new Address(
            rs.getString("street") != null ? rs.getString("street") : "",
            rs.getString("ward") != null ? rs.getString("ward") : "",
            rs.getString("district") != null ? rs.getString("district") : "",
            rs.getString("city") != null ? rs.getString("city") : ""
        );
        
        LocalDate dob = rs.getDate("date_of_birth") != null ? 
                        rs.getDate("date_of_birth").toLocalDate() : null;
        
        return new Student(
            rs.getString("id"),
            rs.getString("full_name"),
            dob,
            rs.getString("email"),
            rs.getString("phone_number"),
            rs.getString("student_code"),
            rs.getString("class_name"),
            rs.getDouble("gpa"),
            address
        );
    }
}
