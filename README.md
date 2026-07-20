# 🚀 ATLAS

> A secure Spring Boot REST API built using layered architecture with JWT Authentication, MySQL, and Spring Security.

---

## 📖 Overview

ATLAS is a backend application developed using **Spring Boot** following industry-standard architecture.

The project demonstrates:

- JWT Authentication
- Role-based Authorization
- RESTful APIs
- Spring Security
- Layered Architecture
- MySQL Database Integration
- Repository Pattern
- Service Layer
- Secure Password Encryption

---

# 🛠 Tech Stack

| Technology | Usage |
|------------|-------|
| Java 21 | Programming Language |
| Spring Boot | Backend Framework |
| Spring Security | Authentication & Authorization |
| JWT | Token-based Authentication |
| Spring Data JPA | ORM |
| Hibernate | Persistence |
| MySQL | Database |
| Maven | Dependency Management |
| Lombok | Boilerplate Reduction |

---

# 📂 Project Structure

```
src
 ├── main
 │    ├── java
 │    │     └── com.example.atlas
 │    │            ├── auth
 │    │            ├── controller
 │    │            ├── entity
 │    │            ├── repository
 │    │            ├── service
 │    │            └── AtlasApplication.java
 │    │
 │    └── resources
 │          └── application.properties
 │
 └── test
```

---

# 🏗 Architecture

```mermaid
flowchart TD

Client --> Controller
Controller --> Service
Service --> Repository
Repository --> MySQL
```

---

# 🔐 Authentication Flow

```mermaid
sequenceDiagram

participant User
participant API
participant Auth
participant DB

User->>API: Login Request
API->>Auth: Validate Credentials
Auth->>DB: Fetch User
DB-->>Auth: User Details
Auth-->>API: Generate JWT
API-->>User: JWT Token
```

---

# 📌 Layer Responsibilities

## Controller

- Handles HTTP Requests
- Returns HTTP Responses
- Calls Service Layer

---

## Service

Contains business logic.

Responsible for:

- Validation
- Authentication
- Processing requests
- Calling Repository Layer

---

## Repository

Responsible for:

- Database operations
- CRUD operations
- Query execution

Uses Spring Data JPA.

---

## Entity

Represents database tables.

Example:

```
User
Role
```

---

# 🔑 Authentication

ATLAS uses **JWT (JSON Web Token)** authentication.

Workflow:

```
User Login
      │
      ▼
Credentials Verified
      │
      ▼
JWT Generated
      │
      ▼
Token Returned
      │
      ▼
Token sent with every request
      │
      ▼
Spring Security validates token
```

---

# 🗄 Database

MySQL is used as the relational database.

Spring Data JPA maps Java objects into database tables using Hibernate.

---

# 🚀 API Flow

```mermaid
graph LR

Client --> Controller
Controller --> Service
Service --> Repository
Repository --> Database
Database --> Repository
Repository --> Service
Service --> Controller
Controller --> Client
```

---

# ⚙ Features

- JWT Authentication
- Secure Password Encryption
- Spring Security Integration
- REST APIs
- Layered Architecture
- MySQL Integration
- Repository Pattern
- Exception Handling
- Clean Code Structure

---

# ▶ Running the Project

### Clone Repository

```bash
git clone https://github.com/prasannaofficial556/atlas.git
```

### Navigate

```bash
cd atlas
```

### Configure Database

Update:

```
application.properties
```

```
spring.datasource.url=
spring.datasource.username=
spring.datasource.password=
```

---

### Run

```bash
mvn spring-boot:run
```

or

```bash
./mvnw spring-boot:run
```

---

# 📚 Future Improvements

- Refresh Tokens
- Email Verification
- Docker Support
- Swagger/OpenAPI Documentation
- Role-Based Access Control
- Logging
- Unit Testing
- Global Exception Handling
- Redis Caching

---

# 📸 Project Preview

```
Client
   │
   ▼
Spring Security
   │
   ▼
JWT Filter
   │
   ▼
Controller
   │
   ▼
Service
   │
   ▼
Repository
   │
   ▼
MySQL
```

---

# 👨‍💻 Author

**Prasanna Kumar Panda**

Backend Developer | Java | Spring Boot | Microservices | SQL | JWT | Spring Security

---

⭐ If you found this project useful, consider giving it a star.
