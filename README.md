# 📁 Law and Order Management System - README

## 📋 Project Overview
The **Law and Order Management System** is a comprehensive web-based solution designed to digitize and streamline police complaint management processes. This system transforms traditional paper-based workflows into an efficient digital platform that enhances communication between citizens and law enforcement agencies.

---

## 🚀 Execution Process

### 📥 Prerequisites Setup

#### 1. **Software Requirements**
```bash
# Install Java JDK 8 or higher
# Download from: https://www.oracle.com/java/technologies/javase-downloads.html

# Install MySQL Server
# Download from: https://dev.mysql.com/downloads/mysql/

# Install Apache Tomcat (if not using embedded Tomcat)
# Download from: https://tomcat.apache.org/download-90.cgi
```

#### 2. **Database Setup**
```sql
-- Create database
CREATE DATABASE law_order_management;

-- Create user
CREATE USER 'law_user'@'localhost' IDENTIFIED BY 'password123';
GRANT ALL PRIVILEGES ON law_order_management.* TO 'law_user'@'localhost';
FLUSH PRIVILEGES;

-- Database will be auto-populated with tables via Hibernate
```

#### 3. **Project Configuration**
Create `src/main/resources/application.properties`:
```properties
# Database Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/law_order_management
spring.datasource.username=law_user
spring.datasource.password=password123

# JPA Configuration
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect

# Server Configuration
server.port=8080
server.servlet.context-path=/law-order

# Spring Security (if implemented)
spring.security.user.name=admin
spring.security.user.password=admin123
```

---

## 🏃‍♂️ Step-by-Step Execution Guide

### 🔧 Step 1: Project Structure Setup
```
law-order-system/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/law/order/
│       │       ├── controller/
│       │       ├── service/
│       │       ├── repository/
│       │       ├── entity/
│       │       └── LawOrderApplication.java
│       └── resources/
│           ├── static/ (HTML, CSS, JS, Bootstrap)
│           ├── templates/
│           └── application.properties
├── pom.xml (Maven) or build.gradle (Gradle)
└── README.md
```

### 📦 Step 2: Dependencies Configuration
**pom.xml** (Maven Dependencies):
```xml
<dependencies>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-web</artifactId>
    </dependency>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-data-jpa</artifactId>
    </dependency>
    <dependency>
        <groupId>mysql</groupId>
        <artifactId>mysql-connector-java</artifactId>
        <version>8.0.33</version>
    </dependency>
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-thymeleaf</artifactId>
    </dependency>
    <dependency>
        <groupId>org.webjars</groupId>
        <artifactId>bootstrap</artifactId>
        <version>5.3.0</version>
    </dependency>
</dependencies>
```

### 🗃️ Step 3: Database Initialization
```bash
# Start MySQL Service
# Windows: Services → Start MySQL
# Linux: sudo systemctl start mysql

# Verify database connection
mysql -u law_user -p law_order_management
```

### 🏗️ Step 4: Build Process
```bash
# Clean and compile project
mvn clean compile

# Run tests
mvn test

# Package application
mvn clean package
```

### ▶️ Step 5: Run Application
```bash
# Method 1: Using Spring Boot Maven Plugin
mvn spring-boot:run

# Method 2: Run packaged JAR
java -jar target/law-order-system-1.0.0.jar

# Method 3: Run from IDE (Eclipse/IntelliJ)
# Right-click LawOrderApplication.java → Run As → Spring Boot App
```

### ✅ Step 6: Application Startup Verification
**Expected Console Output:**
```
2024-01-15 10:30:00.000  INFO 12345 --- [main] o.s.b.w.embedded.tomcat.TomcatWebServer  : Tomcat started on port 8080
2024-01-15 10:30:00.000  INFO 12345 --- [main] c.l.o.LawOrderApplication                : Started LawOrderApplication in 5.567 seconds
2024-01-15 10:30:00.000  INFO 12345 --- [main] j.LocalContainerEntityManagerFactoryBean : Initialized JPA EntityManagerFactory for persistence unit 'default'
```

### 🌐 Step 7: Access Application
```
Main Application URL: http://localhost:8080/law-order

User Registration: http://localhost:8080/law-order/register
Admin Dashboard: http://localhost:8080/law-order/admin/login
Officer Login: http://localhost:8080/law-order/officer/login
```

---

## 🔄 Development Workflow

### 1. **Database Entity Creation**
```java
@Entity
@Table(name = "complaints")
public class Complaint {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String complaintType;
    private String description;
    private String location;
    private LocalDateTime dateTime;
    private String status; // PENDING, ASSIGNED, IN_PROGRESS, RESOLVED
    
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
    
    @ManyToOne
    @JoinColumn(name = "officer_id")
    private Officer assignedOfficer;
}
```

### 2. **Repository Layer**
```java
@Repository
public interface ComplaintRepository extends JpaRepository<Complaint, Long> {
    List<Complaint> findByUserId(Long userId);
    List<Complaint> findByAssignedOfficerId(Long officerId);
    List<Complaint> findByStatus(String status);
}
```

### 3. **Service Layer**
```java
@Service
public class ComplaintService {
    public Complaint registerComplaint(Complaint complaint, User user) {
        complaint.setUser(user);
        complaint.setStatus("PENDING");
        complaint.setDateTime(LocalDateTime.now());
        return complaintRepository.save(complaint);
    }
}
```

### 4. **Controller Layer**
```java
@Controller
@RequestMapping("/user")
public class UserController {
    @PostMapping("/complaint")
    public String registerComplaint(@ModelAttribute Complaint complaint, 
                                   Principal principal) {
        complaintService.registerComplaint(complaint, getUserFromPrincipal(principal));
        return "redirect:/user/dashboard";
    }
}
```

---

## 🧪 Testing Process

### 1. **Application Testing**
```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=ComplaintServiceTest
```

### 2. **Manual Testing Workflow**

#### 👤 User Flow:
1. **Access Application**: http://localhost:8080/law-order
2. **Register Account**: Fill registration form
3. **Login**: Use credentials to login
4. **File Complaint**: Submit complaint with details
5. **Track Status**: Check complaint status updates

#### 👮 Officer Flow:
1. **Officer Login**: http://localhost:8080/law-order/officer/login
2. **View Assigned Cases**: Check dashboard for assigned complaints
3. **Update Progress**: Change status and add investigation notes
4. **Submit Reports**: Complete case documentation

#### 🔐 Admin Flow:
1. **Admin Login**: http://localhost:8080/law-order/admin/login
2. **Manage Users**: View all registered users
3. **Assign Cases**: Assign complaints to available officers
4. **Generate Reports**: Create performance and case reports

### 3. **Database Verification**
```sql
-- Check system data
SELECT * FROM users;
SELECT * FROM officers;
SELECT * FROM complaints;
SELECT * FROM reports;

-- Verify complaint workflow
SELECT c.id, c.complaint_type, c.status, u.name as user_name, o.name as officer_name
FROM complaints c
LEFT JOIN users u ON c.user_id = u.id
LEFT JOIN officers o ON c.assigned_officer_id = o.id;
```

---

## 🔧 Troubleshooting Guide

### ❌ Common Issues & Solutions

#### 1. **Database Connection Failed**
```properties
# Check application.properties
spring.datasource.url=jdbc:mysql://localhost:3306/law_order_management
# Verify MySQL service is running
# Windows: Services → MySQL → Start
# Linux: sudo systemctl status mysql
```

#### 2. **Port 8080 Already in Use**
```bash
# Find and kill process using port 8080
netstat -ano | findstr :8080  # Windows
lsof -i :8080                 # Linux/Mac

# Or change port in application.properties
server.port=8081
```

#### 3. **Build Failures**
```bash
# Clean and rebuild
mvn clean install

# Force update dependencies
mvn clean compile -U
```

#### 4. **Frontend Resources Not Loading**
```java
// Add resource handler in configuration
@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/**")
                .addResourceLocations("classpath:/static/");
    }
}
```

---

## 📊 Deployment Checklist

### ✅ Pre-Deployment Verification
- [ ] Database connection successful
- [ ] All entities created in database
- [ ] User registration working
- [ ] Complaint submission functional
- [ ] Officer assignment working
- [ ] Status updates operational
- [ ] Report generation working

### ✅ Security Checks
- [ ] Password encryption implemented
- [ ] Role-based access control working
- [ ] Session management secure
- [ ] Input validation in place

---

## 🎯 Quick Start Summary

```bash
# Complete setup and run commands
1. Setup MySQL database
2. Update application.properties with DB credentials
3. mvn clean package
4. java -jar target/law-order-system-1.0.0.jar
5. Access http://localhost:8080/law-order
```

---

## 📞 Support & Maintenance

### 🔧 Development Tips
- Use Spring Boot DevTools for automatic reloading during development
- Enable H2 in-memory database for testing without MySQL
- Use Postman for API testing during development
- Implement proper logging with Logback or Log4j2

### 🐛 Debugging
- Check Spring Boot logs for startup issues
- Verify database connection parameters
- Test each module independently
- Use browser developer tools for frontend issues

---

*Last Updated: [Current Date]*  
*Version: 1.0*  
*Spring Boot Version: 2.7+*  
*Java Version: 8+*  
*Database: MySQL 5.7+*  

**🚀 Your Law and Order Management System is now ready! Access at http://localhost:8080/law-order**
