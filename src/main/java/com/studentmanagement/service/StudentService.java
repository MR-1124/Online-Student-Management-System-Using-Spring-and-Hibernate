package com.studentmanagement.service;

import com.studentmanagement.entity.Course;
import com.studentmanagement.entity.Student;
import java.util.List;
import java.util.Optional;

public interface StudentService {
    
    void saveStudent(Student student);
    
    void updateStudent(Student student);
    
    void deleteStudent(Long id);
    
    Optional<Student> findStudentById(Long id);
    
    Optional<Student> findStudentByEmail(String email);
    
    List<Student> findAllStudents();
    
    List<Student> searchStudentsByName(String name);
    
    void enrollStudentInCourse(Long studentId, Long courseId);
    
    void unenrollStudentFromCourse(Long studentId, Long courseId);
    
    List<Course> getStudentCourses(Long studentId);
    
    boolean isStudentEnrolledInCourse(Long studentId, Long courseId);
}