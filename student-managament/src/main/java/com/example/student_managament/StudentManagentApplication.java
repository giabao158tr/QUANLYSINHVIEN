package com.example.student_managament;
import com.example.student_managament.model.*;
import com.example.student_managament.service.*;
import com.example.student_managament.service.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class StudentManagentApplication {
    private static IStudentManager studentManager = new StudentManager();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        // Khởi tạo kết nối database và tạo bảng
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║          HỆ THỐNG QUẢN LÝ SINH VIÊN - JAVA OOP          ║");
        System.out.println("║                    KẾT NỐI MYSQL                         ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
        
        System.out.println("\nĐang khởi tạo kết nối database...");
        
        // Kiểm tra kết nối database
        DatabaseConnection.closeConnection();
        
        // Tạo bảng nếu chưa có
        DatabaseConnection.createTables();
        
        System.out.println("✅ Khởi tạo thành công!");
        
        // Vòng lặp chính của chương trình
        while (true) {
            displayMenu();
            int choice = getIntInput("Chọn chức năng (0-8): ");
            
            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    updateStudent();
                    break;
                case 3:
                    deleteStudent();
                    break;
                case 4:
                    findStudent();
                    break;
                case 5:
                    studentManager.displayAllStudents();
                    break;
                case 6:
                    displayStudentsByClass();
                    break;
                case 7:
                    displayStudentsByGpaRange();
                    break;
                case 8:
                    studentManager.displayStatistics();
                    break;
                case 0:
                    System.out.println("\n╔══════════════════════════════════════════════════════════╗");
                    System.out.println("║           CẢM ƠN BẠN ĐÃ SỬ DỤNG CHƯƠNG TRÌNH            ║");
                    System.out.println("╚══════════════════════════════════════════════════════════╝");
                    DatabaseConnection.closeConnection();
                    scanner.close();
                    System.exit(0);
                    break;
                default:
                    System.out.println("❌ Chức năng không hợp lệ! Vui lòng chọn từ 0-8.");
            }
        }
    }
    
    private static void displayMenu() {
        System.out.println("\n╔══════════════════════════════════════════════════════════╗");
        System.out.println("║                       MENU CHÍNH                          ║");
        System.out.println("╠══════════════════════════════════════════════════════════╣");
        System.out.println("║  1. Thêm sinh viên mới                                   ║");
        System.out.println("║  2. Cập nhật thông tin sinh viên                         ║");
        System.out.println("║  3. Xóa sinh viên                                        ║");
        System.out.println("║  4. Tìm kiếm sinh viên                                   ║");
        System.out.println("║  5. Hiển thị tất cả sinh viên                            ║");
        System.out.println("║  6. Hiển thị sinh viên theo lớp                          ║");
        System.out.println("║  7. Hiển thị sinh viên theo GPA                          ║");
        System.out.println("║  8. Thống kê sinh viên                                   ║");
        System.out.println("║  0. Thoát chương trình                                   ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
    }
    
    private static void addStudent() {
        System.out.println("\n=== THÊM SINH VIÊN MỚI ===");
        
        try {
            System.out.print("Nhập ID: ");
            String id = scanner.nextLine();
            
            System.out.print("Nhập mã sinh viên: ");
            String studentCode = scanner.nextLine();
            
            System.out.print("Nhập họ tên: ");
            String fullName = scanner.nextLine();
            
            LocalDate dob = getDateInput("Nhập ngày sinh (yyyy-mm-dd): ");
            
            System.out.print("Nhập email: ");
            String email = scanner.nextLine();
            
            System.out.print("Nhập số điện thoại: ");
            String phone = scanner.nextLine();
            
            System.out.print("Nhập tên lớp: ");
            String className = scanner.nextLine();
            
            double gpa = getDoubleInput("Nhập GPA (0-10): ");
            
            System.out.println("Nhập địa chỉ:");
            System.out.print("  Số nhà, đường: ");
            String street = scanner.nextLine();
            System.out.print("  Phường/xã: ");
            String ward = scanner.nextLine();
            System.out.print("  Quận/huyện: ");
            String district = scanner.nextLine();
            System.out.print("  Thành phố: ");
            String city = scanner.nextLine();
            
            Address address = new Address(street, ward, district, city);
            Student student = new Student(id, fullName, dob, email, phone, 
                                          studentCode, className, gpa, address);
            
            studentManager.addStudent(student);
            
        } catch (Exception e) {
            System.out.println("❌ Lỗi: " + e.getMessage());
        }
    }
    
    private static void updateStudent() {
        System.out.println("\n=== CẬP NHẬT SINH VIÊN ===");
        
        try {
            System.out.print("Nhập mã sinh viên cần cập nhật: ");
            String studentCode = scanner.nextLine();
            
            Student student = studentManager.findStudent(studentCode);
            if (student == null) {
                return;
            }
            
            System.out.println("\nThông tin hiện tại:");
            student.displayInfo();
            
            System.out.println("\nNhập thông tin mới (Enter để giữ nguyên):");
            
            System.out.print("Họ tên [" + student.getFullName() + "]: ");
            String fullName = scanner.nextLine();
            if (!fullName.isEmpty()) student.setFullName(fullName);
            
            System.out.print("Email [" + student.getEmail() + "]: ");
            String email = scanner.nextLine();
            if (!email.isEmpty()) student.setEmail(email);
            
            System.out.print("Số điện thoại [" + student.getPhoneNumber() + "]: ");
            String phone = scanner.nextLine();
            if (!phone.isEmpty()) student.setPhoneNumber(phone);
            
            System.out.print("Lớp [" + student.getClassName() + "]: ");
            String className = scanner.nextLine();
            if (!className.isEmpty()) student.setClassName(className);
            
            System.out.print("GPA [" + student.getGpa() + "]: ");
            String gpaStr = scanner.nextLine();
            if (!gpaStr.isEmpty()) {
                try {
                    double gpa = Double.parseDouble(gpaStr);
                    if (gpa >= 0 && gpa <= 10) {
                        student.setGpa(gpa);
                    } else {
                        System.out.println("⚠️ GPA không hợp lệ, giữ nguyên giá trị cũ!");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("⚠️ GPA không hợp lệ, giữ nguyên giá trị cũ!");
                }
            }
            
            studentManager.updateStudent(student);
            
        } catch (Exception e) {
            System.out.println("❌ Lỗi: " + e.getMessage());
        }
    }
    
    private static void deleteStudent() {
        System.out.println("\n=== XÓA SINH VIÊN ===");
        
        try {
            System.out.print("Nhập mã sinh viên cần xóa: ");
            String studentCode = scanner.nextLine();
            
            Student student = studentManager.findStudent(studentCode);
            if (student == null) {
                return;
            }
            
            student.displayInfo();
            System.out.print("Bạn có chắc chắn muốn xóa? (y/n): ");
            String confirm = scanner.nextLine();
            
            if (confirm.equalsIgnoreCase("y")) {
                studentManager.deleteStudent(studentCode);
            } else {
                System.out.println("Đã hủy thao tác xóa.");
            }
            
        } catch (Exception e) {
            System.out.println("❌ Lỗi: " + e.getMessage());
        }
    }
    
    private static void findStudent() {
        System.out.println("\n=== TÌM KIẾM SINH VIÊN ===");
        
        try {
            System.out.print("Nhập mã sinh viên: ");
            String studentCode = scanner.nextLine();
            
            Student student = studentManager.findStudent(studentCode);
            if (student != null) {
                student.displayInfo();
            }
            
        } catch (Exception e) {
            System.out.println("❌ Lỗi: " + e.getMessage());
        }
    }
    
    private static void displayStudentsByClass() {
        System.out.print("\nNhập tên lớp: ");
        String className = scanner.nextLine();
        studentManager.displayStudentsByClass(className);
    }
    
    private static void displayStudentsByGpaRange() {
        try {
            double minGpa = getDoubleInput("Nhập GPA tối thiểu: ");
            double maxGpa = getDoubleInput("Nhập GPA tối đa: ");
            studentManager.displayStudentsByGpaRange(minGpa, maxGpa);
        } catch (Exception e) {
            System.out.println("❌ Lỗi: " + e.getMessage());
        }
    }
    
    private static LocalDate getDateInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return LocalDate.parse(scanner.nextLine());
            } catch (DateTimeParseException e) {
                System.out.println("❌ Định dạng ngày không hợp lệ! Vui lòng nhập theo định dạng yyyy-mm-dd");
            }
        }
    }
    
    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("❌ Vui lòng nhập số!");
            }
        }
    }
    
    private static double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                double value = Double.parseDouble(scanner.nextLine());
                if (value >= 0 && value <= 10) {
                    return value;
                } else {
                    System.out.println("❌ GPA phải từ 0 đến 10!");
                }
            } catch (NumberFormatException e) {
                System.out.println("❌ Vui lòng nhập số!");
            }
        }
    }
}