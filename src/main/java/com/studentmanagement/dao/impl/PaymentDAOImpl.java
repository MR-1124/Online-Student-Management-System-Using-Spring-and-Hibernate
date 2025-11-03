package com.studentmanagement.dao.impl;

import com.studentmanagement.dao.PaymentDAO;
import com.studentmanagement.entity.Payment;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class PaymentDAOImpl implements PaymentDAO {
    
    @Autowired
    private SessionFactory sessionFactory;
    
    private Session getCurrentSession() {
        return sessionFactory.getCurrentSession();
    }
    
    @Override
    public void save(Payment payment) {
        getCurrentSession().save(payment);
    }
    
    @Override
    public void update(Payment payment) {
        getCurrentSession().update(payment);
    }
    
    @Override
    public void delete(Long id) {
        Payment payment = getCurrentSession().get(Payment.class, id);
        if (payment != null) {
            getCurrentSession().delete(payment);
        }
    }
    
    @Override
    public Optional<Payment> findById(Long id) {
        Payment payment = getCurrentSession().get(Payment.class, id);
        return Optional.ofNullable(payment);
    }
    
    @Override
    public Optional<Payment> findByTransactionId(String transactionId) {
        Query<Payment> query = getCurrentSession().createQuery(
            "FROM Payment p WHERE p.transactionId = :transactionId", Payment.class);
        query.setParameter("transactionId", transactionId);
        Payment payment = query.uniqueResult();
        return Optional.ofNullable(payment);
    }
    
    @Override
    public List<Payment> findAll() {
        Query<Payment> query = getCurrentSession().createQuery(
            "FROM Payment p ORDER BY p.paymentDate DESC", Payment.class);
        return query.getResultList();
    }
    
    @Override
    public List<Payment> findByStudentId(Long studentId) {
        Query<Payment> query = getCurrentSession().createQuery(
            "FROM Payment p WHERE p.student.id = :studentId ORDER BY p.paymentDate DESC", Payment.class);
        query.setParameter("studentId", studentId);
        return query.getResultList();
    }
    
    @Override
    public List<Payment> findByCourseId(Long courseId) {
        Query<Payment> query = getCurrentSession().createQuery(
            "FROM Payment p WHERE p.course.id = :courseId ORDER BY p.paymentDate DESC", Payment.class);
        query.setParameter("courseId", courseId);
        return query.getResultList();
    }
    
    @Override
    public List<Payment> findByStudentIdAndCourseId(Long studentId, Long courseId) {
        Query<Payment> query = getCurrentSession().createQuery(
            "FROM Payment p WHERE p.student.id = :studentId AND p.course.id = :courseId ORDER BY p.paymentDate DESC", Payment.class);
        query.setParameter("studentId", studentId);
        query.setParameter("courseId", courseId);
        return query.getResultList();
    }
}