package com.studentmanagement.entity;

import javax.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "courses")
public class Course {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "course_code", unique = true, nullable = false)
    private String courseCode;
    
    @Column(name = "course_name", nullable = false)
    private String courseName;
    
    @Column(name = "description")
    private String description;
    
    @Column(name = "credits")
    private Integer credits;
    
    @Column(name = "fee", precision = 10, scale = 2)
    private BigDecimal fee;
    
    @Column(name = "duration_weeks")
    private Integer durationWeeks;
    
    @Column(name = "instructor_name")
    private String instructorName;
    
    @Column(name = "max_students")
    private Integer maxStudents;
    
    @Column(name = "start_date")
    private LocalDate startDate;
    
    @Column(name = "end_date")
    private LocalDate endDate;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "course_status")
    private CourseStatus courseStatus;
    
    @Column(name = "prerequisites")
    private String prerequisites;
    
    @ManyToMany(mappedBy = "courses", fetch = FetchType.LAZY)
    private Set<Student> students = new HashSet<>();
    
    // Constructors
    public Course() {}
    
    public Course(String courseCode, String courseName, String description, Integer credits, BigDecimal fee) {
        this.courseCode = courseCode;
        this.courseName = courseName;
        this.description = description;
        this.credits = credits;
        this.fee = fee;
        this.courseStatus = CourseStatus.ACTIVE;
        this.maxStudents = 30; // Default max students
    }
    
    public Course(String courseCode, String courseName, String description, Integer credits, 
                  BigDecimal fee, Integer durationWeeks, String instructorName, Integer maxStudents,
                  LocalDate startDate, LocalDate endDate, String prerequisites) {
        this.courseCode = courseCode;
        this.courseName = courseName;
        this.description = description;
        this.credits = credits;
        this.fee = fee;
        this.durationWeeks = durationWeeks;
        this.instructorName = instructorName;
        this.maxStudents = maxStudents;
        this.startDate = startDate;
        this.endDate = endDate;
        this.prerequisites = prerequisites;
        this.courseStatus = CourseStatus.ACTIVE;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getCourseCode() { return courseCode; }
    public void setCourseCode(String courseCode) { this.courseCode = courseCode; }
    
    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public Integer getCredits() { return credits; }
    public void setCredits(Integer credits) { this.credits = credits; }
    
    public BigDecimal getFee() { return fee; }
    public void setFee(BigDecimal fee) { this.fee = fee; }
    
    public Set<Student> getStudents() { return students; }
    public void setStudents(Set<Student> students) { this.students = students; }
    
    public Integer getDurationWeeks() { return durationWeeks; }
    public void setDurationWeeks(Integer durationWeeks) { this.durationWeeks = durationWeeks; }
    
    public String getInstructorName() { return instructorName; }
    public void setInstructorName(String instructorName) { this.instructorName = instructorName; }
    
    public Integer getMaxStudents() { return maxStudents; }
    public void setMaxStudents(Integer maxStudents) { this.maxStudents = maxStudents; }
    
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    
    public CourseStatus getCourseStatus() { return courseStatus; }
    public void setCourseStatus(CourseStatus courseStatus) { this.courseStatus = courseStatus; }
    
    public String getPrerequisites() { return prerequisites; }
    public void setPrerequisites(String prerequisites) { this.prerequisites = prerequisites; }
    
    public int getCurrentEnrollment() {
        return students != null ? students.size() : 0;
    }
    
    public boolean isEnrollmentFull() {
        return getCurrentEnrollment() >= maxStudents;
    }
    
    @Override
    public String toString() {
        return "Course{" +
                "id=" + id +
                ", courseCode='" + courseCode + '\'' +
                ", courseName='" + courseName + '\'' +
                ", credits=" + credits +
                ", fee=" + fee +
                '}';
    }
}