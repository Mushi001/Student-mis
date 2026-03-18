# Student Management System

A comprehensive Spring Boot-based student management system built with Java 21, PostgreSQL, and JWT authentication.

## 📋 Overview

This application provides a complete solution for managing students, teachers, courses, enrollments, and administrative tasks in an educational institution. It features role-based access control, RESTful APIs, and modern security practices.

## 🚀 Features

- **User Management**: Multi-role system (Admin, Student, Teacher, Discipline Staff)
- **Course Management**: Create and manage academic courses
- **Enrollment System**: Student course enrollment tracking
- **Authentication & Authorization**: JWT-based secure authentication
- **API Documentation**: Integrated Swagger/OpenAPI documentation
- **Database Integration**: PostgreSQL with JPA/Hibernate
- **Validation**: Input validation and error handling

## 🛠️ Technology Stack

- **Backend**: Spring Boot 3.2.3
- **Language**: Java 21
- **Database**: PostgreSQL
- **Security**: Spring Security with JWT
- **ORM**: Spring Data JPA with Hibernate
- **Documentation**: SpringDoc OpenAPI 3
- **Build Tool**: Maven
- **Testing**: JUnit 5

## 📁 Project Structure

```
src/main/java/org/mushi001/studentmanagement/
├── controllers/          # REST API controllers
├── services/            # Business logic layer
├── repositories/        # Data access layer
├── entities/            # JPA entities
├── dtos/               # Data Transfer Objects
├── security/           # Security configuration
└── configuration/      # Application configuration
```

## 🏗️ Architecture

The application follows a layered architecture pattern:

- **Controllers**: Handle HTTP requests and responses
- **Services**: Implement business logic
- **Repositories**: Manage database operations
- **Entities**: Represent database tables
- **DTOs**: Transfer data between layers

## 📋 Prerequisites

- Java 21 or higher
- Maven 3.6 or higher
- PostgreSQL 12 or higher
- IDE (IntelliJ IDEA, Eclipse, or VS Code)

## 🚀 Quick Start

### 1. Database Setup

Create a PostgreSQL database:

```sql
CREATE DATABASE mis;
```

### 2. Configuration

Update `src/main/resources/application.properties` with your database credentials:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/mis
spring.datasource.username=postgres
spring.datasource.password=your_password
```

### 3. Build and Run

```bash
# Using Maven wrapper
./mvnw clean install
./mvnw spring-boot:run

# Or using system Maven
mvn clean install
mvn spring-boot:run
```

The application will start on `http://localhost:9090`

## 📚 API Documentation

Once the application is running, access the Swagger UI at:
```
http://localhost:9090/swagger-ui.html
```

## 🔐 Authentication

The application uses JWT tokens for authentication. Include the token in the Authorization header:

```
Authorization: Bearer <your-jwt-token>
```

## 🧪 Testing

Run the test suite:

```bash
./mvnw test
```

## 📊 Database Schema

The application manages the following entities:

- **Admin**: System administrators
- **Student**: Student information and records
- **Teacher**: Teacher profiles and assignments
- **DisciplineStaff**: Discipline management staff
- **Course**: Academic courses
- **Enrollment**: Student-course relationships

## 🔧 Configuration

Key configuration options in `application.properties`:

- `server.port`: Application port (default: 9090)
- `spring.jpa.hibernate.ddl-auto`: Database schema management
- `spring.jpa.show-sql`: SQL query logging
- `springdoc.api-docs.enabled`: API documentation toggle

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests for new functionality
5. Submit a pull request

## 📝 License

This project is licensed under the MIT License.

## 🐛 Issues

If you encounter any issues or have suggestions, please create an issue in the repository.

## 📞 Support

For support and questions, please contact the development team.

---

**Version**: 0.0.1-SNAPSHOT  
**Last Updated**: 2025-03-18
