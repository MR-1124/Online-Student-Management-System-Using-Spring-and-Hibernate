package com.studentmanagement.dao;

import com.studentmanagement.entity.Course;
import java.util.List;
import java.util.Optional;

public interface CourseDAO {
    
    void save(Course course);
    
    void update(Course course);
    
    void delete(Long id);
    
    Optional<Course> findById(Long id);
    
    Optional<Course> findByCourseCode(String courseCode);
    
    List<Course> findAll();
    
    List<Course> findByCourseNameContaining(String courseName);
    
    List<Course> findCoursesByStudentId(Long studentId);
}