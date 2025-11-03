package com.studentmanagement;

import com.studentmanagement.config.AppConfig;
import com.studentmanagement.controller.StudentManagementController;
import com.studentmanagement.service.DataInitializationService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class StudentManagementApplication {
    
    public static void main(String[] args) {
        System.out.println("Starting Online Student Management System...");
        
        try {
            // Initialize Spring Application Context
            ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
            
            // Initialize sample data
            DataInitializationService dataService = context.getBean(DataInitializationService.class);
            dataService.initializeSampleData();
            
            // Start the application
            StudentManagementController controller = context.getBean(StudentManagementController.class);
            controller.showMainMenu();
            
        } catch (Exception e) {
            System.err.println("Error starting application: " + e.getMessage());
            e.printStackTrace();
        }
    }
}