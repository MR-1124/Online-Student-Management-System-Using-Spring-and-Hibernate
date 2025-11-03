package com.studentmanagement.dao;

import com.studentmanagement.entity.Student;
import java.util.List;
import java.util.Optional;

public interface StudentDAO {
    
    void save(Student student);
    
    void update(Student student);
    
    void delete(Long id);
    
    Optional<Student> findById(Long id);
    
    Optional<Student> findByEmail(String email);
    
    List<Student> findAll();
    
    List<Student> findByFirstNameContaining(String firstName);
    
    List<Student> findByLastNameContaining(String lastName);
    
    List<Student> findStudentsEnrolledInCourse(Long courseId);
}