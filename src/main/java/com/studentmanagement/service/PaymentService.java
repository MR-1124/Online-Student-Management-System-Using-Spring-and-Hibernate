package com.studentmanagement.service;

import com.studentmanagement.entity.Payment;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface PaymentService {
    
    String processPayment(Long studentId, Long courseId, BigDecimal amount, String description);
    
    String processRefund(String transactionId, String reason);
    
    void updatePaymentStatus(Long paymentId, String status);
    
    Optional<Payment> findPaymentById(Long id);
    
    Optional<Payment> findPaymentByTransactionId(String transactionId);
    
    List<Payment> findAllPayments();
    
    List<Payment> findPaymentsByStudent(Long studentId);
    
    List<Payment> findPaymentsByCourse(Long courseId);
    
    BigDecimal calculateTotalPayments(Long studentId);
    
    BigDecimal calculateOutstandingBalance(Long studentId);
}