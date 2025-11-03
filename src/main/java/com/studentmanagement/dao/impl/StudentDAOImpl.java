package com.studentmanagement.dao.impl;

import com.studentmanagement.dao.StudentDAO;
import com.studentmanagement.entity.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class StudentDAOImpl implements StudentDAO {
    
    @Autowired
    private SessionFactory sessionFactory;
    
    private Session getCurrentSession() {
        return sessionFactory.getCurrentSession();
    }
    
    @Override
    public void save(Student student) {
        getCurrentSession().save(student);
    }
    
    @Override
    public void update(Student student) {
        getCurrentSession().update(student);
    }
    
    @Override
    public void delete(Long id) {
        Student student = getCurrentSession().get(Student.class, id);
        if (student != null) {
            getCurrentSession().delete(student);
        }
    }
    
    @Override
    public Optional<Student> findById(Long id) {
        Student student = getCurrentSession().get(Student.class, id);
        return Optional.ofNullable(student);
    }
    
    @Override
    public Optional<Student> findByEmail(String email) {
        Query<Student> query = getCurrentSession().createQuery(
            "FROM Student s WHERE s.email = :email", Student.class);
        query.setParameter("email", email);
        Student student = query.uniqueResult();
        return Optional.ofNullable(student);
    }
    
    @Override
    public List<Student> findAll() {
        Query<Student> query = getCurrentSession().createQuery(
            "FROM Student s ORDER BY s.lastName, s.firstName", Student.class);
        return query.getResultList();
    }
    
    @Override
    public List<Student> findByFirstNameContaining(String firstName) {
        Query<Student> query = getCurrentSession().createQuery(
            "FROM Student s WHERE s.firstName LIKE :firstName", Student.class);
        query.setParameter("firstName", "%" + firstName + "%");
        return query.getResultList();
    }
    
    @Override
    public List<Student> findByLastNameContaining(String lastName) {
        Query<Student> query = getCurrentSession().createQuery(
            "FROM Student s WHERE s.lastName LIKE :lastName", Student.class);
        query.setParameter("lastName", "%" + lastName + "%");
        return query.getResultList();
    }
    
    @Override
    public List<Student> findStudentsEnrolledInCourse(Long courseId) {
        Query<Student> query = getCurrentSession().createQuery(
            "SELECT s FROM Student s JOIN s.courses c WHERE c.id = :courseId", Student.class);
        query.setParameter("courseId", courseId);
        return query.getResultList();
    }
}