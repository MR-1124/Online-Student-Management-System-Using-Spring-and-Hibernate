# Online Student Management System

A comprehensive Spring and Hibernate-based application demonstrating:
- Dependency Injection using Spring Java-based configuration
- CRUD operations using Hibernate ORM
- Transaction Management for fee payment and refund operations
- Integration of Spring + Hibernate for real-world data management

## Features

### Student Management
- Add, update, delete, and search students
- View all students with detailed information
- Student enrollment tracking

### Course Management
- Manage course catalog
- Course enrollment and unenrollment
- Track student-course relationships

### Payment Management
- Process fee payments with transaction management
- Handle refunds with proper transaction rollback
- Payment history tracking
- Outstanding balance calculations
- Transaction ID generation and tracking

### Transaction Management
- Atomic operations for payments and refunds
- Data consistency across multiple database operations
- Proper rollback on transaction failures

## Technology Stack

- **Spring Framework 5.3.21** - Dependency Injection and Transaction Management
- **Hibernate 5.6.9** - ORM for database operations
- **MySQL 8.0** - Database
- **HikariCP** - Connection pooling
- **Maven** - Build tool
- **Java 11** - Programming language

## Project Structure

```
src/main/java/com/studentmanagement/
├── config/
│   ├── AppConfig.java          # Main Spring configuration
│   └── DatabaseConfig.java     # Database and Hibernate configuration
├── entity/
│   ├── Student.java            # Student entity with JPA annotations
│   ├── Course.java             # Course entity
│   └── Payment.java            # Payment entity with enums
├── dao/
│   ├── StudentDAO.java         # Student data access interface
│   ├── CourseDAO.java          # Course data access interface
│   ├── PaymentDAO.java         # Payment data access interface
│   └── impl/                   # DAO implementations
├── service/
│   ├── StudentService.java     # Student business logic interface
│   ├── CourseService.java      # Course business logic interface
│   ├── PaymentService.java     # Payment business logic interface
│   └── impl/                   # Service implementations with @Transactional
├── controller/
│   └── StudentManagementController.java  # Console-based UI controller
└── StudentManagementApplication.java     # Main application class
```

## Database Setup

1. Install MySQL 8.0
2. Create a database named `student_management`:
   ```sql
   CREATE DATABASE student_management;
   ```
3. Update database credentials in `src/main/resources/database.properties`:
   ```properties
   db.username=your_username
   db.password=your_password
   ```

## Running the Application

1. Clone the repository
2. Navigate to the project directory
3. Ensure MySQL is running and database is created
4. Run the application:
   ```bash
   mvn clean compile exec:java -Dexec.mainClass="com.studentmanagement.StudentManagementApplication"
   ```

## Key Spring and Hibernate Concepts Demonstrated

### 1. Dependency Injection
- **Java-based Configuration**: Using `@Configuration` and `@Bean` annotations
- **Component Scanning**: Automatic bean discovery with `@Component`, `@Service`, `@Repository`
- **Autowiring**: Dependency injection using `@Autowired`

### 2. Hibernate ORM Features
- **Entity Mapping**: JPA annotations for entity-relational mapping
- **Relationships**: `@ManyToMany`, `@OneToMany` relationships
- **Session Management**: Hibernate SessionFactory integration
- **HQL Queries**: Custom queries using Hibernate Query Language

### 3. Transaction Management
- **Declarative Transactions**: Using `@Transactional` annotation
- **Transaction Propagation**: Proper transaction boundaries
- **Rollback Scenarios**: Automatic rollback on exceptions
- **Read-only Transactions**: Performance optimization for queries

### 4. Design Patterns
- **DAO Pattern**: Data Access Object pattern for database operations
- **Service Layer Pattern**: Business logic separation
- **Repository Pattern**: Data access abstraction

## Sample Operations

The application includes sample data initialization with:
- 4 sample courses (Java, Spring, Hibernate, Web Development)
- 4 sample students
- Interactive console menu for all operations

### Available Operations:
1. **Student Management**: Add, view, search, update, delete students
2. **Course Enrollment**: Enroll/unenroll students in courses
3. **Payment Processing**: Process payments and refunds with transaction management
4. **Reporting**: View student and payment reports

## Transaction Management Examples

### Payment Processing
```java
@Transactional
public String processPayment(Long studentId, Long courseId, BigDecimal amount, String description) {
    // Multiple database operations in single transaction
    // Automatic rollback on any exception
}
```

### Refund Processing
```java
@Transactional
public String processRefund(String transactionId, String reason) {
    // Validates original payment
    // Creates refund record
    // Updates payment status
    // All operations are atomic
}
```

## Configuration Highlights

### Spring Configuration
- Java-based configuration without XML
- Component scanning for automatic bean discovery
- Transaction management configuration
- DataSource configuration with connection pooling

### Hibernate Configuration
- SessionFactory setup with Spring integration
- Entity scanning and mapping
- Connection pooling with HikariCP
- SQL logging and formatting for development

This project serves as a comprehensive example of Spring and Hibernate integration, demonstrating real-world patterns and best practices for enterprise Java applications.