package com.studentmanagement.service.impl;

import com.studentmanagement.dao.CourseDAO;
import com.studentmanagement.dao.StudentDAO;
import com.studentmanagement.entity.Course;
import com.studentmanagement.entity.Student;
import com.studentmanagement.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class StudentServiceImpl implements StudentService {
    
    @Autowired
    private StudentDAO studentDAO;
    
    @Autowired
    private CourseDAO courseDAO;
    
    @Override
    public void saveStudent(Student student) {
        studentDAO.save(student);
    }
    
    @Override
    public void updateStudent(Student student) {
        studentDAO.update(student);
    }
    
    @Override
    public void deleteStudent(Long id) {
        Optional<Student> studentOpt = studentDAO.findById(id);
        if (studentOpt.isPresent()) {
            Student student = studentOpt.get();
            // Remove student from all courses before deletion
            student.getCourses().clear();
            studentDAO.update(student);
            studentDAO.delete(id);
        }
    }
    
    @Override
    @Transactional(readOnly = true)
    public Optional<Student> findStudentById(Long id) {
        return studentDAO.findById(id);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Optional<Student> findStudentByEmail(String email) {
        return studentDAO.findByEmail(email);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Student> findAllStudents() {
        return studentDAO.findAll();
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Student> searchStudentsByName(String name) {
        List<Student> students = studentDAO.findByFirstNameContaining(name);
        students.addAll(studentDAO.findByLastNameContaining(name));
        return students;
    }
    
    @Override
    public void enrollStudentInCourse(Long studentId, Long courseId) {
        Optional<Student> studentOpt = studentDAO.findById(studentId);
        Optional<Course> courseOpt = courseDAO.findById(courseId);
        
        if (studentOpt.isPresent() && courseOpt.isPresent()) {
            Student student = studentOpt.get();
            Course course = courseOpt.get();
            
            if (!student.getCourses().contains(course)) {
                student.addCourse(course);
                studentDAO.update(student);
            }
        }
    }
    
    @Override
    public void unenrollStudentFromCourse(Long studentId, Long courseId) {
        Optional<Student> studentOpt = studentDAO.findById(studentId);
        Optional<Course> courseOpt = courseDAO.findById(courseId);
        
        if (studentOpt.isPresent() && courseOpt.isPresent()) {
            Student student = studentOpt.get();
            Course course = courseOpt.get();
            
            if (student.getCourses().contains(course)) {
                student.removeCourse(course);
                studentDAO.update(student);
            }
        }
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Course> getStudentCourses(Long studentId) {
        return courseDAO.findCoursesByStudentId(studentId);
    }
    
    @Override
    @Transactional(readOnly = true)
    public boolean isStudentEnrolledInCourse(Long studentId, Long courseId) {
        Optional<Student> studentOpt = studentDAO.findById(studentId);
        Optional<Course> courseOpt = courseDAO.findById(courseId);
        
        if (studentOpt.isPresent() && courseOpt.isPresent()) {
            return studentOpt.get().getCourses().contains(courseOpt.get());
        }
        return false;
    }
}