package com.studentmanagement.service.impl;

import com.studentmanagement.dao.CourseDAO;
import com.studentmanagement.entity.Course;
import com.studentmanagement.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CourseServiceImpl implements CourseService {
    
    @Autowired
    private CourseDAO courseDAO;
    
    @Override
    public void saveCourse(Course course) {
        courseDAO.save(course);
    }
    
    @Override
    public void updateCourse(Course course) {
        courseDAO.update(course);
    }
    
    @Override
    public void deleteCourse(Long id) {
        courseDAO.delete(id);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Optional<Course> findCourseById(Long id) {
        return courseDAO.findById(id);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Optional<Course> findCourseByCourseCode(String courseCode) {
        return courseDAO.findByCourseCode(courseCode);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Course> findAllCourses() {
        return courseDAO.findAll();
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Course> searchCoursesByName(String courseName) {
        return courseDAO.findByCourseNameContaining(courseName);
    }
}