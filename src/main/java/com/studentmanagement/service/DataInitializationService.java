package com.studentmanagement.service;

import com.studentmanagement.dao.CourseDAO;
import com.studentmanagement.dao.StudentDAO;
import com.studentmanagement.entity.Course;
import com.studentmanagement.entity.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class DataInitializationService {
    
    @Autowired
    private StudentDAO studentDAO;
    
    @Autowired
    private CourseDAO courseDAO;
    
    public void initializeSampleData() {
        System.out.println("Initializing sample data...");
        
        // Check if data already exists
        List<Course> existingCourses = courseDAO.findAll();
        if (!existingCourses.isEmpty()) {
            System.out.println("Sample data already exists. Skipping initialization.");
            return;
        }
        
        // Create sample courses with enhanced details
        Course javaCourse = new Course("CS101", "Java Programming", 
            "Introduction to Java programming language", 3, new BigDecimal("1500.00"),
            12, "Dr. Smith", 25, LocalDate.now().plusDays(30), 
            LocalDate.now().plusDays(114), "Basic programming knowledge");
            
        Course springCourse = new Course("CS201", "Spring Framework", 
            "Advanced Spring Framework development", 4, new BigDecimal("2000.00"),
            16, "Prof. Johnson", 20, LocalDate.now().plusDays(45), 
            LocalDate.now().plusDays(157), "Java Programming (CS101)");
            
        Course hibernateCourse = new Course("CS301", "Hibernate ORM", 
            "Object-Relational Mapping with Hibernate", 3, new BigDecimal("1800.00"),
            10, "Dr. Williams", 30, LocalDate.now().plusDays(60), 
            LocalDate.now().plusDays(130), "Database fundamentals, Java");
            
        Course webCourse = new Course("CS401", "Web Development", 
            "Full-stack web development", 5, new BigDecimal("2500.00"),
            20, "Ms. Davis", 15, LocalDate.now().plusDays(15), 
            LocalDate.now().plusDays(155), "HTML, CSS, JavaScript basics");
        
        courseDAO.save(javaCourse);
        courseDAO.save(springCourse);
        courseDAO.save(hibernateCourse);
        courseDAO.save(webCourse);
        
        // Create sample students with enhanced details
        Student student1 = new Student("John", "Doe", "john.doe@email.com", 
            "123-456-7890", LocalDate.of(1995, 5, 15),
            "123 Main St, City, State 12345", "Mary Doe", "123-456-7891");
            
        Student student2 = new Student("Jane", "Smith", "jane.smith@email.com", 
            "098-765-4321", LocalDate.of(1996, 8, 22),
            "456 Oak Ave, City, State 12346", "Robert Smith", "098-765-4322");
            
        Student student3 = new Student("Mike", "Johnson", "mike.johnson@email.com", 
            "555-123-4567", LocalDate.of(1994, 12, 10),
            "789 Pine Rd, City, State 12347", "Linda Johnson", "555-123-4568");
            
        Student student4 = new Student("Sarah", "Williams", "sarah.williams@email.com", 
            "777-888-9999", LocalDate.of(1997, 3, 8),
            "321 Elm St, City, State 12348", "David Williams", "777-888-9998");
        
        studentDAO.save(student1);
        studentDAO.save(student2);
        studentDAO.save(student3);
        studentDAO.save(student4);
        
        System.out.println("Sample data initialized successfully!");
        System.out.println("Created 4 courses and 4 students.");
        System.out.println("You can now use the system to manage enrollments and payments.");
    }
}