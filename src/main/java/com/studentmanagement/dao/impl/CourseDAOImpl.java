package com.studentmanagement.dao.impl;

import com.studentmanagement.dao.CourseDAO;
import com.studentmanagement.entity.Course;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class CourseDAOImpl implements CourseDAO {
    
    @Autowired
    private SessionFactory sessionFactory;
    
    private Session getCurrentSession() {
        return sessionFactory.getCurrentSession();
    }
    
    @Override
    public void save(Course course) {
        getCurrentSession().save(course);
    }
    
    @Override
    public void update(Course course) {
        getCurrentSession().update(course);
    }
    
    @Override
    public void delete(Long id) {
        Course course = getCurrentSession().get(Course.class, id);
        if (course != null) {
            getCurrentSession().delete(course);
        }
    }
    
    @Override
    public Optional<Course> findById(Long id) {
        Course course = getCurrentSession().get(Course.class, id);
        return Optional.ofNullable(course);
    }
    
    @Override
    public Optional<Course> findByCourseCode(String courseCode) {
        Query<Course> query = getCurrentSession().createQuery(
            "FROM Course c WHERE c.courseCode = :courseCode", Course.class);
        query.setParameter("courseCode", courseCode);
        Course course = query.uniqueResult();
        return Optional.ofNullable(course);
    }
    
    @Override
    public List<Course> findAll() {
        Query<Course> query = getCurrentSession().createQuery(
            "FROM Course c ORDER BY c.courseName", Course.class);
        return query.getResultList();
    }
    
    @Override
    public List<Course> findByCourseNameContaining(String courseName) {
        Query<Course> query = getCurrentSession().createQuery(
            "FROM Course c WHERE c.courseName LIKE :courseName", Course.class);
        query.setParameter("courseName", "%" + courseName + "%");
        return query.getResultList();
    }
    
    @Override
    public List<Course> findCoursesByStudentId(Long studentId) {
        Query<Course> query = getCurrentSession().createQuery(
            "SELECT c FROM Course c JOIN c.students s WHERE s.id = :studentId", Course.class);
        query.setParameter("studentId", studentId);
        return query.getResultList();
    }
}