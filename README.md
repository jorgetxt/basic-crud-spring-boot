# Course Service

Backend API built with Spring Boot, PostgreSQL and Maven.

The application provides a complete CRUD for courses using:
- REST APIs
- DTO validation
- PostgreSQL persistence
- JPA / Hibernate
- Global exception handling

---

# Technologies

- Java 21
- Spring Boot 3
- Maven
- PostgreSQL
- Docker
- Lombok
- Spring Data JPA

---

# Project Structure

```txt
course-service/
│
├── .mvn
├── src
│   └── main
│       ├── java/com/jorge/courseservice
│       │   ├── controller
│       │   ├── service
│       │   ├── repository
│       │   ├── entity
│       │   ├── dto
│       │   ├── exception
│       │   └── CourseServiceApplication.java
│       │
│       └── resources
│           └── application.properties
│
├── pom.xml
├── mvnw
├── mvnw.cmd
├── docker-compose.yml
├── .gitignore
└── README.md
```

---

# Project Setup

## 1. Create Project

Go to:

https://start.spring.io/

Use the following configuration:

| Field | Value |
|---|---|
| Project | Maven |
| Language | Java |
| Spring Boot | 3.x |
| Group | com.jorge |
| Artifact | course-service |
| Java | 21 |

---

## 2. Select Dependencies

Add the following dependencies:

- Spring Web
- Spring Data JPA
- PostgreSQL Driver
- Validation
- Lombok

---

## 3. Generate Project

Click:

```txt
GENERATE
```

Download and extract the project.

---

## 4. Open Project

Open ONLY the root folder:

```txt
course-service
```

inside IntelliJ IDEA.

Do not open a parent folder.

---

## 5. Configure JDK

In IntelliJ:

```txt
File
→ Project Structure
→ SDK
```

Select:

```txt
Java 21
```

---

## 6. Configure PostgreSQL

Create a file named:

```txt
docker-compose.yml
```

in the project root.

Add:

```yaml
services:

  postgres:
    image: postgres:17
    container_name: course-db

    environment:
      POSTGRES_DB: course_db
      POSTGRES_USER: postgres
      POSTGRES_PASSWORD: postgres

    ports:
      - "5432:5432"
```

---

## 7. Start Database

Run:

```bash
docker compose up -d
```

---

## 8. Configure Application

Create:

```txt
src/main/resources/application.properties
```

Add:

```properties
spring.application.name=course-service

spring.datasource.url=jdbc:postgresql://localhost:5432/course_db
spring.datasource.username=postgres
spring.datasource.password=postgres

spring.jpa.hibernate.ddl-auto=update

spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

---

## 9. Install Dependencies

Run:

```bash
mvn clean install
```

---

## 10. Run Application

### Windows

```bash
mvnw.cmd spring-boot:run
```

### Linux / Mac

```bash
./mvnw spring-boot:run
```

Or run:

```txt
CourseServiceApplication
```

from IntelliJ IDEA.

---

# API Endpoints

## Get All Courses

```http
GET /courses
```

---

## Get Course By Id

```http
GET /courses/{id}
```

---

## Create Course

```http
POST /courses
```

### Body

```json
{
  "title": "Spring Boot",
  "description": "Learn Spring Boot"
}
```

---

## Update Course

```http
PUT /courses/{id}
```

### Body

```json
{
  "title": "Spring Boot Advanced",
  "description": "Updated course"
}
```

---

## Delete Course

```http
DELETE /courses/{id}
```

---

# Architecture

## Controller Layer

Handles HTTP requests and responses.

Example:
- GET /courses
- POST /courses

---

## Service Layer

Contains business logic and orchestrates repository access.

---

## Repository Layer

Uses Spring Data JPA for database operations.

Examples:
- findAll()
- findById()
- save()
- delete()

---

## DTO Layer

Handles request validation and API payload structure.

Validation uses:
- @NotBlank
- @Valid

---

## Entity Layer

Maps Java classes to PostgreSQL tables using JPA annotations.

Examples:
- @Entity
- @Table
- @Id

---

# Database

The application uses:
- PostgreSQL
- JPA
- Hibernate

Hibernate automatically creates and updates tables using:

```properties
spring.jpa.hibernate.ddl-auto=update
```

---

# Exception Handling

Global exception handling is implemented using:

```java
@RestControllerAdvice
```

Custom exceptions return structured JSON responses.

Example:

```json
{
  "message": "Course with id 99 not found",
  "status": 404
}
```

---

# Recommended .gitignore

```gitignore
# Maven
target/

# IntelliJ
.idea/
*.iml
out/

# VSCode
.vscode/

# Logs
*.log

# OS
.DS_Store
Thumbs.db
```
