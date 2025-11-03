package com.studentmanagement.service.impl;

import com.studentmanagement.dao.CourseDAO;
import com.studentmanagement.dao.PaymentDAO;
import com.studentmanagement.dao.StudentDAO;
import com.studentmanagement.entity.Course;
import com.studentmanagement.entity.Payment;
import com.studentmanagement.entity.PaymentStatus;
import com.studentmanagement.entity.PaymentType;
import com.studentmanagement.entity.Student;
import com.studentmanagement.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class PaymentServiceImpl implements PaymentService {
    
    @Autowired
    private PaymentDAO paymentDAO;
    
    @Autowired
    private StudentDAO studentDAO;
    
    @Autowired
    private CourseDAO courseDAO;
    
    @Override
    public String processPayment(Long studentId, Long courseId, BigDecimal amount, String description) {
        Optional<Student> studentOpt = studentDAO.findById(studentId);
        Optional<Course> courseOpt = courseDAO.findById(courseId);
        
        if (studentOpt.isEmpty()) {
            throw new RuntimeException("Student not found with ID: " + studentId);
        }
        
        if (courseOpt.isEmpty()) {
            throw new RuntimeException("Course not found with ID: " + courseId);
        }
        
        Student student = studentOpt.get();
        Course course = courseOpt.get();
        
        // Create payment record
        Payment payment = new Payment(student, course, amount, 
            PaymentType.PAYMENT, description);
        
        try {
            // Simulate payment processing
            paymentDAO.save(payment);
            
            // Update payment status to completed
            payment.setPaymentStatus(PaymentStatus.COMPLETED);
            paymentDAO.update(payment);
            
            return payment.getTransactionId();
            
        } catch (Exception e) {
            // Update payment status to failed
            payment.setPaymentStatus(PaymentStatus.FAILED);
            paymentDAO.update(payment);
            throw new RuntimeException("Payment processing failed: " + e.getMessage());
        }
    }
    
    @Override
    public String processRefund(String transactionId, String reason) {
        Optional<Payment> originalPaymentOpt = paymentDAO.findByTransactionId(transactionId);
        
        if (originalPaymentOpt.isEmpty()) {
            throw new RuntimeException("Original payment not found with transaction ID: " + transactionId);
        }
        
        Payment originalPayment = originalPaymentOpt.get();
        
        if (!originalPayment.getPaymentStatus().equals(PaymentStatus.COMPLETED)) {
            throw new RuntimeException("Cannot refund a payment that is not completed");
        }
        
        // Create refund record
        Payment refund = new Payment(originalPayment.getStudent(), originalPayment.getCourse(),
            originalPayment.getAmount(), PaymentType.REFUND, reason);
        
        try {
            paymentDAO.save(refund);
            
            // Update refund status to completed
            refund.setPaymentStatus(PaymentStatus.COMPLETED);
            paymentDAO.update(refund);
            
            return refund.getTransactionId();
            
        } catch (Exception e) {
            refund.setPaymentStatus(PaymentStatus.FAILED);
            paymentDAO.update(refund);
            throw new RuntimeException("Refund processing failed: " + e.getMessage());
        }
    }
    
    @Override
    public void updatePaymentStatus(Long paymentId, String status) {
        Optional<Payment> paymentOpt = paymentDAO.findById(paymentId);
        if (paymentOpt.isPresent()) {
            Payment payment = paymentOpt.get();
            payment.setPaymentStatus(PaymentStatus.valueOf(status.toUpperCase()));
            paymentDAO.update(payment);
        }
    }
    
    @Override
    @Transactional(readOnly = true)
    public Optional<Payment> findPaymentById(Long id) {
        return paymentDAO.findById(id);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Optional<Payment> findPaymentByTransactionId(String transactionId) {
        return paymentDAO.findByTransactionId(transactionId);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Payment> findAllPayments() {
        return paymentDAO.findAll();
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Payment> findPaymentsByStudent(Long studentId) {
        return paymentDAO.findByStudentId(studentId);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Payment> findPaymentsByCourse(Long courseId) {
        return paymentDAO.findByCourseId(courseId);
    }
    
    @Override
    @Transactional(readOnly = true)
    public BigDecimal calculateTotalPayments(Long studentId) {
        List<Payment> payments = paymentDAO.findByStudentId(studentId);
        return payments.stream()
            .filter(p -> p.getPaymentStatus().equals(PaymentStatus.COMPLETED))
            .filter(p -> p.getPaymentType().equals(PaymentType.PAYMENT))
            .map(Payment::getAmount)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
    
    @Override
    @Transactional(readOnly = true)
    public BigDecimal calculateOutstandingBalance(Long studentId) {
        Optional<Student> studentOpt = studentDAO.findById(studentId);
        if (studentOpt.isEmpty()) {
            return BigDecimal.ZERO;
        }
        
        Student student = studentOpt.get();
        BigDecimal totalCourseFees = student.getCourses().stream()
            .map(Course::getFee)
            .reduce(BigDecimal.ZERO, BigDecimal::add);
        
        BigDecimal totalPayments = calculateTotalPayments(studentId);
        
        return totalCourseFees.subtract(totalPayments);
    }
}