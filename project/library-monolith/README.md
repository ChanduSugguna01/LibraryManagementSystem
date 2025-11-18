# Library Management System - Monolith

A complete, runnable Spring Boot monolithic application implementing a simple Library Management System (LMS) using Spring Data JPA, H2 in-memory database, and Spring Actuator.

## Technology Stack

- **Java Version**: 21 (LTS)
- **Build Tool**: Maven
- **Framework**: Spring Boot 3.2.0
- **Database**: H2 (in-memory)
- **Data Access**: Spring Data JPA
- **Utilities**: Lombok, Spring Boot Actuator

## Project Structure

```
library-monolith/
├── pom.xml                                          # Maven configuration
├── src/
│   ├── main/
│   │   ├── java/com/library/
│   │   │   ├── LibraryManagementApplication.java   # Main Spring Boot application class
│   │   │   ├── controller/                         # REST API endpoints
│   │   │   │   ├── BookController.java
│   │   │   │   ├── UserController.java
│   │   │   │   └── BorrowRecordController.java
│   │   │   ├── service/                            # Business logic layer
│   │   │   │   ├── BookService.java
│   │   │   │   ├── UserService.java
│   │   │   │   └── BorrowRecordService.java
│   │   │   ├── repository/                         # JPA data access interfaces
│   │   │   │   ├── BookRepository.java
│   │   │   │   ├── UserRepository.java
│   │   │   │   └── BorrowRecordRepository.java
│   │   │   ├── entity/                             # JPA persistence models
│   │   │   │   ├── Book.java
│   │   │   │   ├── User.java
│   │   │   │   └── BorrowRecord.java
│   │   │   └── dto/                                # Data Transfer Objects
│   │   │       ├── BookDTO.java
│   │   │       ├── UserDTO.java
│   │   │       └── BorrowRequest.java
│   │   └── resources/
│   │       └── application.properties              # H2, JPA, Actuator configuration
│   └── test/
│       └── java/...
└── README.md
```

## Building the Project

### Prerequisites

- Java 21 (LTS)
- Maven 3.6 or higher

### Build Steps

```bash
cd /home/raghu-ram/Documents/microservices/project/library-monolith
mvn clean install
```

**Output**: A standalone JAR file is created at:
```
target/library-monolith-0.0.1-SNAPSHOT.jar
```

## Running the Application

### Option 1: Maven

```bash
cd /home/raghu-ram/Documents/microservices/project/library-monolith
mvn spring-boot:run
```

### Option 2: Standalone JAR

```bash
java -jar /home/raghu-ram/Documents/microservices/project/library-monolith/target/library-monolith-0.0.1-SNAPSHOT.jar
```

### Option 3: IDE

Run the main class: `com.library.LibraryManagementApplication`

The application will start on **http://localhost:8080**

## Accessing the Application

### H2 Database Console

- **URL**: http://localhost:8080/h2-console
- **JDBC URL**: `jdbc:h2:mem:librarydb`
- **User**: `sa`
- **Password**: `password`

### Spring Boot Actuator

- **Health**: http://localhost:8080/actuator/health
- **All Endpoints**: http://localhost:8080/actuator

## REST API Endpoints

### Books Management

#### Create a Book
```bash
curl -X POST -H "Content-Type: application/json" \
  -d '{"title":"The Microservices Book","author":"J. Doe","isbn":"1234567890","totalCopies":5}' \
  http://localhost:8080/api/books
```

#### Get All Books
```bash
curl http://localhost:8080/api/books
```

#### Get Book by ID
```bash
curl http://localhost:8080/api/books/1
```

### Users Management

#### Create a User
```bash
curl -X POST -H "Content-Type: application/json" \
  -d '{"name":"Alice","email":"alice@lib.com","membershipType":"PREMIUM"}' \
  http://localhost:8080/api/users
```

#### Get All Users
```bash
curl http://localhost:8080/api/users
```

#### Get User by ID
```bash
curl http://localhost:8080/api/users/1
```

### Borrowing Operations

#### Borrow a Book
Assuming User ID 1 and Book ID 1:
```bash
curl -X POST -H "Content-Type: application/json" \
  -d '{"userId":1,"bookId":1}' \
  http://localhost:8080/api/borrows/borrow
```

#### Return a Book
```bash
curl -X POST -H "Content-Type: application/json" \
  -d '{"userId":1,"bookId":1}' \
  http://localhost:8080/api/borrows/return
```

#### Get Active Borrows for a User
```bash
curl http://localhost:8080/api/borrows/user/1/active
```

## Data Models

### Book Entity
- `id` (Long): Primary key, auto-generated
- `title` (String): Book title
- `author` (String): Author name
- `isbn` (String): ISBN code
- `totalCopies` (int): Total number of copies available
- `availableCopies` (int): Number of copies currently available for borrowing

### User Entity
- `id` (Long): Primary key, auto-generated
- `name` (String): User's full name
- `email` (String): User's email address
- `membershipType` (String): Membership level (e.g., "STANDARD", "PREMIUM")

### BorrowRecord Entity
- `id` (Long): Primary key, auto-generated
- `bookId` (Long): Reference to the Book entity
- `userId` (Long): Reference to the User entity
- `borrowDate` (LocalDate): Date when the book was borrowed
- `returnDate` (LocalDate): Date when the book was returned (null if not returned yet)

## Key Features

✅ Complete CRUD operations for Books and Users  
✅ Book borrowing and returning with copy management  
✅ Track active borrows by user  
✅ H2 in-memory database (no external dependencies)  
✅ Spring Data JPA for data persistence  
✅ RESTful API design with proper HTTP status codes  
✅ Transactional business logic in services  
✅ Lombok for reduced boilerplate code  
✅ Spring Actuator for monitoring and health checks  
✅ Comprehensive logging with DEBUG level for `com.library` package  

## Configuration Details

### Database Configuration
```properties
spring.datasource.url=jdbc:h2:mem:librarydb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=password
```

### JPA/Hibernate Configuration
```properties
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### Actuator Configuration
```properties
management.endpoints.web.exposure.include=*
management.endpoint.health.show-details=always
```

## Example Workflow

1. **Start the application** (port 8080)
2. **Create a user** (POST /api/users)
3. **Create a book** (POST /api/books)
4. **Borrow a book** (POST /api/borrows/borrow)
5. **View active borrows** (GET /api/borrows/user/{userId}/active)
6. **Return a book** (POST /api/borrows/return)
7. **Verify availability** (GET /api/books/{bookId})

## Error Handling

The API returns appropriate HTTP status codes:
- **200 OK**: Successful GET/POST (for returns)
- **201 CREATED**: Successful POST (for creates)
- **400 BAD REQUEST**: Invalid request or business logic error (e.g., no available copies)
- **404 NOT FOUND**: Resource not found or no active borrow record

## Notes

- The H2 database is in-memory; all data is lost when the application stops
- Lombok requires IDE support (plugin) to avoid warnings in editors
- The project is ready for migration to microservices architecture
- All entities store foreign key IDs instead of relationships for simplicity

## Future Enhancements

- Add fine management for overdue books
- Implement user authentication and authorization
- Add reservation system for books
- Implement pagination for large result sets
- Add integration tests
- Deploy to cloud platforms (AWS, Azure, GCP)
- Split into microservices (Book Service, User Service, Borrow Service)
