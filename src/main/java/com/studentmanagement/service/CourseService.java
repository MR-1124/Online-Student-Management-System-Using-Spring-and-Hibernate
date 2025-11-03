package com.studentmanagement.service;

import com.studentmanagement.entity.Course;
import java.util.List;
import java.util.Optional;

public interface CourseService {
    
    void saveCourse(Course course);
    
    void updateCourse(Course course);
    
    void deleteCourse(Long id);
    
    Optional<Course> findCourseById(Long id);
    
    Optional<Course> findCourseByCourseCode(String courseCode);
    
    List<Course> findAllCourses();
    
    List<Course> searchCoursesByName(String courseName);
}