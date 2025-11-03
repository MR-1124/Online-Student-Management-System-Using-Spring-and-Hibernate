package com.studentmanagement.controller;

import com.studentmanagement.entity.Course;
import com.studentmanagement.entity.CourseStatus;
import com.studentmanagement.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

@Component
public class CourseManagementController {
    
    @Autowired
    private CourseService courseService;
    
    private Scanner scanner = new Scanner(System.in);
    
    public void showCourseMenu() {
        while (true) {
            System.out.println("\n=== Course Management ===");
            System.out.println("1. Add New Course");
            System.out.println("2. View All Courses");
            System.out.println("3. Search Course");
            System.out.println("4. Update Course");
            System.out.println("5. Delete Course");
            System.out.println("6. View Course Details");
            System.out.println("7. Update Course Status");
            System.out.println("8. View Course Statistics");
            System.out.println("9. Back to Main Menu");
            System.out.print("Choose an option: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1:
                    addCourse();
                    break;
                case 2:
                    viewAllCourses();
                    break;
                case 3:
                    searchCourse();
                    break;
                case 4:
                    updateCourse();
                    break;
                case 5:
                    deleteCourse();
                    break;
                case 6:
                    viewCourseDetails();
                    break;
                case 7:
                    updateCourseStatus();
                    break;
                case 8:
                    viewCourseStatistics();
                    break;
                case 9:
                    return;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
    
    private void addCourse() {
        System.out.println("\n=== Add New Course ===");
        
        System.out.print("Course Code: ");
        String courseCode = scanner.nextLine();
        
        System.out.print("Course Name: ");
        String courseName = scanner.nextLine();
        
        System.out.print("Description: ");
        String description = scanner.nextLine();
        
        System.out.print("Credits: ");
        Integer credits = scanner.nextInt();
        
        System.out.print("Fee: ");
        BigDecimal fee = scanner.nextBigDecimal();
        
        System.out.print("Duration (weeks): ");
        Integer durationWeeks = scanner.nextInt();
        scanner.nextLine();
        
        System.out.print("Instructor Name: ");
        String instructorName = scanner.nextLine();
        
        System.out.print("Maximum Students: ");
        Integer maxStudents = scanner.nextInt();
        scanner.nextLine();
        
        System.out.print("Start Date (YYYY-MM-DD): ");
        String startDateStr = scanner.nextLine();
        LocalDate startDate = null;
        try {
            startDate = LocalDate.parse(startDateStr);
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format. Using current date.");
            startDate = LocalDate.now();
        }
        
        System.out.print("End Date (YYYY-MM-DD): ");
        String endDateStr = scanner.nextLine();
        LocalDate endDate = null;
        try {
            endDate = LocalDate.parse(endDateStr);
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date format. Calculating end date based on duration.");
            endDate = startDate.plusWeeks(durationWeeks);
        }
        
        System.out.print("Prerequisites (optional): ");
        String prerequisites = scanner.nextLine();
        
        try {
            Course course = new Course(courseCode, courseName, description, credits, fee,
                                     durationWeeks, instructorName, maxStudents, startDate, endDate, prerequisites);
            courseService.saveCourse(course);
            System.out.println("Course added successfully!");
        } catch (Exception e) {
            System.out.println("Error adding course: " + e.getMessage());
        }
    }
    
    private void viewAllCourses() {
        System.out.println("\n=== All Courses ===");
        List<Course> courses = courseService.findAllCourses();
        
        if (courses.isEmpty()) {
            System.out.println("No courses found.");
            return;
        }
        
        System.out.printf("%-5s %-10s %-25s %-8s %-10s %-15s %-10s %-12s%n", 
            "ID", "Code", "Name", "Credits", "Fee", "Instructor", "Enrolled", "Status");
        System.out.println("----------------------------------------------------------------------------------------");
        
        for (Course course : courses) {
            System.out.printf("%-5d %-10s %-25s %-8d %-10.2f %-15s %-10s %-12s%n",
                course.getId(), course.getCourseCode(), course.getCourseName(),
                course.getCredits(), course.getFee(), 
                course.getInstructorName() != null ? course.getInstructorName() : "TBA",
                course.getCurrentEnrollment() + "/" + course.getMaxStudents(),
                course.getCourseStatus());
        }
    }
    
    private void searchCourse() {
        System.out.print("Enter course name or code to search: ");
        String searchTerm = scanner.nextLine();
        
        List<Course> courses = courseService.searchCoursesByName(searchTerm);
        Optional<Course> courseByCode = courseService.findCourseByCourseCode(searchTerm);
        
        if (courseByCode.isPresent() && !courses.contains(courseByCode.get())) {
            courses.add(courseByCode.get());
        }
        
        if (courses.isEmpty()) {
            System.out.println("No courses found matching: " + searchTerm);
            return;
        }
        
        System.out.println("\n=== Search Results ===");
        for (Course course : courses) {
            displayCourseDetails(course);
            System.out.println("------------------------");
        }
    }
    
    private void viewCourseDetails() {
        System.out.print("Enter course ID: ");
        Long id = scanner.nextLong();
        scanner.nextLine();
        
        Optional<Course> courseOpt = courseService.findCourseById(id);
        if (courseOpt.isEmpty()) {
            System.out.println("Course not found with ID: " + id);
            return;
        }
        
        displayCourseDetails(courseOpt.get());
    }
    
    private void displayCourseDetails(Course course) {
        System.out.println("\n=== Course Details ===");
        System.out.println("ID: " + course.getId());
        System.out.println("Code: " + course.getCourseCode());
        System.out.println("Name: " + course.getCourseName());
        System.out.println("Description: " + course.getDescription());
        System.out.println("Credits: " + course.getCredits());
        System.out.println("Fee: $" + course.getFee());
        System.out.println("Duration: " + course.getDurationWeeks() + " weeks");
        System.out.println("Instructor: " + (course.getInstructorName() != null ? course.getInstructorName() : "TBA"));
        System.out.println("Enrollment: " + course.getCurrentEnrollment() + "/" + course.getMaxStudents());
        System.out.println("Start Date: " + course.getStartDate());
        System.out.println("End Date: " + course.getEndDate());
        System.out.println("Status: " + course.getCourseStatus());
        System.out.println("Prerequisites: " + (course.getPrerequisites() != null ? course.getPrerequisites() : "None"));
        System.out.println("Enrollment Full: " + (course.isEnrollmentFull() ? "Yes" : "No"));
    }
    
    private void updateCourse() {
        System.out.print("Enter course ID to update: ");
        Long id = scanner.nextLong();
        scanner.nextLine();
        
        Optional<Course> courseOpt = courseService.findCourseById(id);
        if (courseOpt.isEmpty()) {
            System.out.println("Course not found with ID: " + id);
            return;
        }
        
        Course course = courseOpt.get();
        System.out.println("Current course details:");
        displayCourseDetails(course);
        
        System.out.print("New Course Name (current: " + course.getCourseName() + "): ");
        String courseName = scanner.nextLine();
        if (!courseName.trim().isEmpty()) {
            course.setCourseName(courseName);
        }
        
        System.out.print("New Description (current: " + course.getDescription() + "): ");
        String description = scanner.nextLine();
        if (!description.trim().isEmpty()) {
            course.setDescription(description);
        }
        
        System.out.print("New Fee (current: " + course.getFee() + "): ");
        String feeStr = scanner.nextLine();
        if (!feeStr.trim().isEmpty()) {
            try {
                course.setFee(new BigDecimal(feeStr));
            } catch (NumberFormatException e) {
                System.out.println("Invalid fee format. Keeping current value.");
            }
        }
        
        System.out.print("New Instructor (current: " + course.getInstructorName() + "): ");
        String instructor = scanner.nextLine();
        if (!instructor.trim().isEmpty()) {
            course.setInstructorName(instructor);
        }
        
        try {
            courseService.updateCourse(course);
            System.out.println("Course updated successfully!");
        } catch (Exception e) {
            System.out.println("Error updating course: " + e.getMessage());
        }
    }
    
    private void updateCourseStatus() {
        System.out.print("Enter course ID: ");
        Long id = scanner.nextLong();
        scanner.nextLine();
        
        Optional<Course> courseOpt = courseService.findCourseById(id);
        if (courseOpt.isEmpty()) {
            System.out.println("Course not found with ID: " + id);
            return;
        }
        
        Course course = courseOpt.get();
        System.out.println("Current status: " + course.getCourseStatus());
        System.out.println("Available statuses:");
        for (CourseStatus status : CourseStatus.values()) {
            System.out.println("- " + status);
        }
        
        System.out.print("Enter new status: ");
        String statusStr = scanner.nextLine().toUpperCase();
        
        try {
            CourseStatus newStatus = CourseStatus.valueOf(statusStr);
            course.setCourseStatus(newStatus);
            courseService.updateCourse(course);
            System.out.println("Course status updated successfully!");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid status. Please try again.");
        } catch (Exception e) {
            System.out.println("Error updating course status: " + e.getMessage());
        }
    }
    
    private void deleteCourse() {
        System.out.print("Enter course ID to delete: ");
        Long id = scanner.nextLong();
        scanner.nextLine();
        
        Optional<Course> courseOpt = courseService.findCourseById(id);
        if (courseOpt.isEmpty()) {
            System.out.println("Course not found with ID: " + id);
            return;
        }
        
        Course course = courseOpt.get();
        System.out.println("Course to delete:");
        displayCourseDetails(course);
        
        if (course.getCurrentEnrollment() > 0) {
            System.out.println("Warning: This course has " + course.getCurrentEnrollment() + " enrolled students.");
        }
        
        System.out.print("Are you sure you want to delete this course? (y/N): ");
        String confirm = scanner.nextLine();
        
        if (confirm.equalsIgnoreCase("y")) {
            try {
                courseService.deleteCourse(id);
                System.out.println("Course deleted successfully!");
            } catch (Exception e) {
                System.out.println("Error deleting course: " + e.getMessage());
            }
        } else {
            System.out.println("Delete operation cancelled.");
        }
    }
    
    private void viewCourseStatistics() {
        List<Course> courses = courseService.findAllCourses();
        
        if (courses.isEmpty()) {
            System.out.println("No courses available for statistics.");
            return;
        }
        
        System.out.println("\n=== Course Statistics ===");
        System.out.println("Total Courses: " + courses.size());
        
        long activeCourses = courses.stream().filter(c -> c.getCourseStatus() == CourseStatus.ACTIVE).count();
        long completedCourses = courses.stream().filter(c -> c.getCourseStatus() == CourseStatus.COMPLETED).count();
        long fullCourses = courses.stream().filter(Course::isEnrollmentFull).count();
        
        System.out.println("Active Courses: " + activeCourses);
        System.out.println("Completed Courses: " + completedCourses);
        System.out.println("Full Courses: " + fullCourses);
        
        int totalEnrollments = courses.stream().mapToInt(Course::getCurrentEnrollment).sum();
        int totalCapacity = courses.stream().mapToInt(Course::getMaxStudents).sum();
        
        System.out.println("Total Enrollments: " + totalEnrollments);
        System.out.println("Total Capacity: " + totalCapacity);
        System.out.println("Overall Utilization: " + String.format("%.2f%%", 
            totalCapacity > 0 ? (totalEnrollments * 100.0 / totalCapacity) : 0));
        
        BigDecimal totalRevenue = courses.stream()
            .map(c -> c.getFee().multiply(BigDecimal.valueOf(c.getCurrentEnrollment())))
            .reduce(BigDecimal.ZERO, BigDecimal::add);
        
        System.out.println("Total Revenue: $" + totalRevenue);
    }
}