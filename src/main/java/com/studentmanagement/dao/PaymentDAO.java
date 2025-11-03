package com.studentmanagement.dao;

import com.studentmanagement.entity.Payment;
import java.util.List;
import java.util.Optional;

public interface PaymentDAO {
    
    void save(Payment payment);
    
    void update(Payment payment);
    
    void delete(Long id);
    
    Optional<Payment> findById(Long id);
    
    Optional<Payment> findByTransactionId(String transactionId);
    
    List<Payment> findAll();
    
    List<Payment> findByStudentId(Long studentId);
    
    List<Payment> findByCourseId(Long courseId);
    
    List<Payment> findByStudentIdAndCourseId(Long studentId, Long courseId);
}