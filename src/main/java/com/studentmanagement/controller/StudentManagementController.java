package com.studentmanagement.controller;

import com.studentmanagement.entity.Course;
import com.studentmanagement.entity.Payment;
import com.studentmanagement.entity.PaymentStatus;
import com.studentmanagement.entity.PaymentType;
import com.studentmanagement.entity.Student;
import com.studentmanagement.service.PaymentService;
import com.studentmanagement.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

@Component
public class StudentManagementController {
    
    @Autowired
    private StudentService studentService;
    
    @Autowired
    private PaymentService paymentService;
    
    @Autowired
    private CourseManagementController courseManagementController;
    
    private Scanner scanner = new Scanner(System.in);
    
    public void showMainMenu() {
        while (true) {
            System.out.println("\n=== Online Student Management System ===");
            System.out.println("1. Student Management");
            System.out.println("2. Course Management");
            System.out.println("3. Course Enrollment");
            System.out.println("4. Payment Management");
            System.out.println("5. Reports");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            switch (choice) {
                case 1:
                    showStudentMenu();
                    break;
                case 2:
                    courseManagementController.showCourseMenu();
                    break;
                case 3:
                    showEnrollmentMenu();
                    break;
                case 4:
                    showPaymentMenu();
                    break;
                case 5:
                    showReportsMenu();
                    break;
                case 6:
                    System.out.println("Thank you for using Student Management System!");
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
    
    private void showStudentMenu() {
        while (true) {
            System.out.println("\n=== Student Management ===");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Back to Main Menu");
            System.out.print("Choose an option: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewAllStudents();
                    break;
                case 3:
                    searchStudent();
                    break;
                case 4:
                    updateStudent();
                    break;
                case 5:
                    deleteStudent();
                    break;
                case 6:
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
    
    private void addStudent() {
        System.out.println("\n=== Add New Student ===");
        System.out.print("First Name: ");
        String firstName = scanner.nextLine();
        
        System.out.print("Last Name: ");
        String lastName = scanner.nextLine();
        
        System.out.print("Email: ");
        String email = scanner.nextLine();
        
        System.out.print("Phone: ");
        String phone = scanner.nextLine();
        
        System.out.print("Date of Birth (YYYY-MM-DD): ");
        String dobStr = scanner.nextLine();
        LocalDate dateOfBirth;
        try {
            dateOfBirth = LocalDate.parse(dobStr);
        } catch (Exception e) {
            System.out.println("Invalid date format. Using default date.");
            dateOfBirth = LocalDate.of(2000, 1, 1);
        }
        
        System.out.print("Address: ");
        String address = scanner.nextLine();
        
        System.out.print("Emergency Contact Name: ");
        String emergencyContact = scanner.nextLine();
        
        System.out.print("Emergency Contact Phone: ");
        String emergencyPhone = scanner.nextLine();
        
        try {
            Student student = new Student(firstName, lastName, email, phone, dateOfBirth,
                                        address, emergencyContact, emergencyPhone);
            studentService.saveStudent(student);
            System.out.println("Student added successfully with ID: " + student.getId());
        } catch (Exception e) {
            System.out.println("Error adding student: " + e.getMessage());
        }
    }
    
    private void viewAllStudents() {
        System.out.println("\n=== All Students ===");
        List<Student> students = studentService.findAllStudents();
        
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        
        System.out.printf("%-5s %-20s %-25s %-15s %-12s %-10s%n", 
            "ID", "Full Name", "Email", "Phone", "Status", "Courses");
        System.out.println("----------------------------------------------------------------------------------------");
        
        for (Student student : students) {
            // Get course count safely
            List<Course> studentCourses = studentService.getStudentCourses(student.getId());
            int courseCount = studentCourses.size();
            
            System.out.printf("%-5d %-20s %-25s %-15s %-12s %-10d%n",
                student.getId(), student.getFullName(), student.getEmail(), 
                student.getPhone(), 
                student.getStudentStatus() != null ? student.getStudentStatus() : "ACTIVE", 
                courseCount);
        }
    }
    
    private void searchStudent() {
        System.out.print("Enter student name to search: ");
        String name = scanner.nextLine();
        
        List<Student> students = studentService.searchStudentsByName(name);
        
        if (students.isEmpty()) {
            System.out.println("No students found with name containing: " + name);
            return;
        }
        
        System.out.println("\n=== Search Results ===");
        for (Student student : students) {
            System.out.println(student);
        }
    }
    
    private void updateStudent() {
        System.out.print("Enter student ID to update: ");
        Long id = scanner.nextLong();
        scanner.nextLine();
        
        Optional<Student> studentOpt = studentService.findStudentById(id);
        if (studentOpt.isEmpty()) {
            System.out.println("Student not found with ID: " + id);
            return;
        }
        
        Student student = studentOpt.get();
        System.out.println("Current student details: " + student);
        
        System.out.print("New First Name (current: " + student.getFirstName() + "): ");
        String firstName = scanner.nextLine();
        if (!firstName.trim().isEmpty()) {
            student.setFirstName(firstName);
        }
        
        System.out.print("New Last Name (current: " + student.getLastName() + "): ");
        String lastName = scanner.nextLine();
        if (!lastName.trim().isEmpty()) {
            student.setLastName(lastName);
        }
        
        System.out.print("New Phone (current: " + student.getPhone() + "): ");
        String phone = scanner.nextLine();
        if (!phone.trim().isEmpty()) {
            student.setPhone(phone);
        }
        
        try {
            studentService.updateStudent(student);
            System.out.println("Student updated successfully!");
        } catch (Exception e) {
            System.out.println("Error updating student: " + e.getMessage());
        }
    }
    
    private void deleteStudent() {
        System.out.print("Enter student ID to delete: ");
        Long id = scanner.nextLong();
        scanner.nextLine();
        
        Optional<Student> studentOpt = studentService.findStudentById(id);
        if (studentOpt.isEmpty()) {
            System.out.println("Student not found with ID: " + id);
            return;
        }
        
        System.out.println("Student to delete: " + studentOpt.get());
        System.out.print("Are you sure? (y/N): ");
        String confirm = scanner.nextLine();
        
        if (confirm.equalsIgnoreCase("y")) {
            try {
                studentService.deleteStudent(id);
                System.out.println("Student deleted successfully!");
            } catch (Exception e) {
                System.out.println("Error deleting student: " + e.getMessage());
            }
        } else {
            System.out.println("Delete operation cancelled.");
        }
    }
    
    private void showEnrollmentMenu() {
        System.out.println("\n=== Course Enrollment ===");
        System.out.println("1. Enroll Student in Course");
        System.out.println("2. Unenroll Student from Course");
        System.out.println("3. View Student Courses");
        System.out.println("4. Back to Main Menu");
        System.out.print("Choose an option: ");
        
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        switch (choice) {
            case 1:
                enrollStudent();
                break;
            case 2:
                unenrollStudent();
                break;
            case 3:
                viewStudentCourses();
                break;
            case 4:
                return;
            default:
                System.out.println("Invalid option. Please try again.");
        }
    }
    
    private void enrollStudent() {
        System.out.print("Enter student ID: ");
        Long studentId = scanner.nextLong();
        System.out.print("Enter course ID: ");
        Long courseId = scanner.nextLong();
        scanner.nextLine();
        
        try {
            studentService.enrollStudentInCourse(studentId, courseId);
            System.out.println("Student enrolled successfully!");
        } catch (Exception e) {
            System.out.println("Error enrolling student: " + e.getMessage());
        }
    }
    
    private void unenrollStudent() {
        System.out.print("Enter student ID: ");
        Long studentId = scanner.nextLong();
        System.out.print("Enter course ID: ");
        Long courseId = scanner.nextLong();
        scanner.nextLine();
        
        try {
            studentService.unenrollStudentFromCourse(studentId, courseId);
            System.out.println("Student unenrolled successfully!");
        } catch (Exception e) {
            System.out.println("Error unenrolling student: " + e.getMessage());
        }
    }
    
    private void viewStudentCourses() {
        System.out.print("Enter student ID: ");
        Long studentId = scanner.nextLong();
        scanner.nextLine();
        
        List<Course> courses = studentService.getStudentCourses(studentId);
        
        if (courses.isEmpty()) {
            System.out.println("Student is not enrolled in any courses.");
            return;
        }
        
        System.out.println("\n=== Student Courses ===");
        for (Course course : courses) {
            System.out.println(course);
        }
    }
    
    private void showPaymentMenu() {
        while (true) {
            System.out.println("\n=== Payment Management ===");
            System.out.println("1. Process Payment");
            System.out.println("2. Process Refund");
            System.out.println("3. View Payment History");
            System.out.println("4. Check Outstanding Balance");
            System.out.println("5. View Overdue Payments");
            System.out.println("6. Generate Payment Report");
            System.out.println("7. Back to Main Menu");
            System.out.print("Choose an option: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1:
                    processPayment();
                    break;
                case 2:
                    processRefund();
                    break;
                case 3:
                    viewPaymentHistory();
                    break;
                case 4:
                    checkOutstandingBalance();
                    break;
                case 5:
                    viewOverduePayments();
                    break;
                case 6:
                    generatePaymentReport();
                    break;
                case 7:
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
    
    private void processPayment() {
        System.out.println("\n=== Process Payment ===");
        
        // First, let's show available students and courses
        System.out.println("Available Students:");
        List<Student> students = studentService.findAllStudents();
        for (Student student : students.subList(0, Math.min(5, students.size()))) {
            System.out.println(student.getId() + ". " + student.getFullName() + " (" + student.getEmail() + ")");
        }
        
        System.out.print("Enter student ID: ");
        Long studentId = scanner.nextLong();
        
        // Show courses for this student
        Optional<Student> studentOpt = studentService.findStudentById(studentId);
        if (studentOpt.isEmpty()) {
            System.out.println("Student not found!");
            return;
        }
        
        Student student = studentOpt.get();
        System.out.println("Courses for " + student.getFullName() + ":");
        List<Course> studentCourses = studentService.getStudentCourses(studentId);
        
        if (studentCourses.isEmpty()) {
            System.out.println("Student is not enrolled in any courses.");
            return;
        }
        
        for (Course course : studentCourses) {
            System.out.println(course.getId() + ". " + course.getCourseName() + " - Fee: $" + course.getFee());
        }
        
        System.out.print("Enter course ID: ");
        Long courseId = scanner.nextLong();
        
        System.out.print("Enter payment amount: ");
        BigDecimal amount = scanner.nextBigDecimal();
        scanner.nextLine();
        
        System.out.print("Enter description: ");
        String description = scanner.nextLine();
        
        System.out.println("Payment Methods:");
        System.out.println("1. CASH");
        System.out.println("2. CREDIT_CARD");
        System.out.println("3. DEBIT_CARD");
        System.out.println("4. BANK_TRANSFER");
        System.out.println("5. ONLINE_PAYMENT");
        System.out.print("Choose payment method (1-5): ");
        int methodChoice = scanner.nextInt();
        scanner.nextLine();
        
        String[] methods = {"CASH", "CREDIT_CARD", "DEBIT_CARD", "BANK_TRANSFER", "ONLINE_PAYMENT"};
        String paymentMethod = methods[Math.max(0, Math.min(methodChoice - 1, methods.length - 1))];
        
        try {
            String transactionId = paymentService.processPayment(studentId, courseId, amount, description);
            System.out.println("Payment processed successfully!");
            System.out.println("Transaction ID: " + transactionId);
            System.out.println("Payment Method: " + paymentMethod);
            System.out.println("Amount: $" + amount);
        } catch (Exception e) {
            System.out.println("Error processing payment: " + e.getMessage());
        }
    }
    
    private void processRefund() {
        System.out.print("Enter transaction ID for refund: ");
        String transactionId = scanner.nextLine();
        System.out.print("Enter refund reason: ");
        String reason = scanner.nextLine();
        
        try {
            String refundTransactionId = paymentService.processRefund(transactionId, reason);
            System.out.println("Refund processed successfully! Refund Transaction ID: " + refundTransactionId);
        } catch (Exception e) {
            System.out.println("Error processing refund: " + e.getMessage());
        }
    }
    
    private void viewPaymentHistory() {
        System.out.print("Enter student ID: ");
        Long studentId = scanner.nextLong();
        scanner.nextLine();
        
        List<Payment> payments = paymentService.findPaymentsByStudent(studentId);
        
        if (payments.isEmpty()) {
            System.out.println("No payment history found for student.");
            return;
        }
        
        System.out.println("\n=== Payment History ===");
        for (Payment payment : payments) {
            System.out.println(payment);
        }
    }
    
    private void checkOutstandingBalance() {
        System.out.print("Enter student ID: ");
        Long studentId = scanner.nextLong();
        scanner.nextLine();
        
        BigDecimal balance = paymentService.calculateOutstandingBalance(studentId);
        System.out.println("Outstanding balance: $" + balance);
    }
    
    private void showReportsMenu() {
        System.out.println("\n=== Reports ===");
        System.out.println("1. All Students Report");
        System.out.println("2. All Payments Report");
        System.out.println("3. Back to Main Menu");
        System.out.print("Choose an option: ");
        
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        switch (choice) {
            case 1:
                viewAllStudents();
                break;
            case 2:
                viewAllPayments();
                break;
            case 3:
                return;
            default:
                System.out.println("Invalid option. Please try again.");
        }
    }
    
    private void viewAllPayments() {
        System.out.println("\n=== All Payments ===");
        List<Payment> payments = paymentService.findAllPayments();
        
        if (payments.isEmpty()) {
            System.out.println("No payments found.");
            return;
        }
        
        System.out.printf("%-5s %-15s %-10s %-12s %-15s %-20s%n", 
            "ID", "Transaction ID", "Amount", "Type", "Status", "Date");
        System.out.println("--------------------------------------------------------------------------------");
        
        for (Payment payment : payments) {
            System.out.printf("%-5d %-15s %-10.2f %-12s %-15s %-20s%n",
                payment.getId(), payment.getTransactionId(), payment.getAmount(),
                payment.getPaymentType(), payment.getPaymentStatus(), 
                payment.getPaymentDate().toString().substring(0, 16));
        }
    }
    
    private void viewOverduePayments() {
        System.out.println("\n=== Overdue Payments ===");
        List<Payment> allPayments = paymentService.findAllPayments();
        
        List<Payment> overduePayments = allPayments.stream()
            .filter(Payment::isOverdue)
            .collect(java.util.stream.Collectors.toList());
        
        if (overduePayments.isEmpty()) {
            System.out.println("No overdue payments found.");
            return;
        }
        
        System.out.printf("%-5s %-20s %-15s %-10s %-15s%n", 
            "ID", "Student", "Course", "Amount", "Due Date");
        System.out.println("------------------------------------------------------------------------");
        
        for (Payment payment : overduePayments) {
            System.out.printf("%-5d %-20s %-15s %-10.2f %-15s%n",
                payment.getId(), 
                payment.getStudent().getFullName(),
                payment.getCourse().getCourseName(),
                payment.getAmount(),
                payment.getDueDate() != null ? payment.getDueDate().toString().substring(0, 10) : "N/A");
        }
    }
    
    private void generatePaymentReport() {
        System.out.println("\n=== Payment Report ===");
        List<Payment> payments = paymentService.findAllPayments();
        
        if (payments.isEmpty()) {
            System.out.println("No payments available for report.");
            return;
        }
        
        BigDecimal totalPayments = payments.stream()
            .filter(p -> p.getPaymentType() == PaymentType.PAYMENT && 
                        p.getPaymentStatus() == PaymentStatus.COMPLETED)
            .map(Payment::getAmount)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
        
        BigDecimal totalRefunds = payments.stream()
            .filter(p -> p.getPaymentType() == PaymentType.REFUND && 
                        p.getPaymentStatus() == PaymentStatus.COMPLETED)
            .map(Payment::getAmount)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
        
        long completedPayments = payments.stream()
            .filter(p -> p.getPaymentStatus() == PaymentStatus.COMPLETED)
            .count();
        
        long pendingPayments = payments.stream()
            .filter(p -> p.getPaymentStatus() == PaymentStatus.PENDING)
            .count();
        
        long failedPayments = payments.stream()
            .filter(p -> p.getPaymentStatus() == PaymentStatus.FAILED)
            .count();
        
        System.out.println("Total Payments: " + payments.size());
        System.out.println("Completed Payments: " + completedPayments);
        System.out.println("Pending Payments: " + pendingPayments);
        System.out.println("Failed Payments: " + failedPayments);
        System.out.println("Total Payment Amount: $" + totalPayments);
        System.out.println("Total Refund Amount: $" + totalRefunds);
        System.out.println("Net Revenue: $" + totalPayments.subtract(totalRefunds));
    }
}