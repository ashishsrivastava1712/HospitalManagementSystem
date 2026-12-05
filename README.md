# Hospital Management System - Spring Boot & JWT REST API

A secure, enterprise-ready backend REST API application engineered with Spring Boot, Spring Security, JSON Web Tokens (JWT), Spring Data JPA, and MySQL. This system provides centralized patient registration, healthcare records management, and role-based stateless authentication for clinical and administrative staff.

---

## 1. Project Overview

In healthcare institutions, managing patient records, medical admissions, and clinical histories across legacy or decentralized systems frequently results in data silos, operational latency, and privacy compliance risks. 

The Hospital Management System addresses these challenges by offering a centralized, secure RESTful web service. It enables hospital administrators, doctors, and medical personnel to manage patient records securely. All interactions with sensitive patient data require cryptographically signed JSON Web Tokens (JWT) verified against role-secured endpoints.

The application is structured into two core subsystems:
1. Authentication & Security Subsystem: Handles user onboarding, credential verification, BCrypt password hashing, token issuance, and stateless request filtering via Spring Security.
2. Patient Record Management Subsystem: Provides complete CRUD (Create, Read, Update, Delete) capabilities for patient demographics, medical condition tracking, and contact data.

---

## 2. Problem Statement & Motivation

Traditional healthcare data management systems often suffer from key architectural deficiencies:
* Vulnerable Authentication: Unsecured endpoints or session-based state management that do not scale across distributed services or mobile clinical applications.
* Weak Data Isolation: Direct coupling between database models and API consumers, exposing sensitive fields to unauthorized callers.
* Inconsistent Validation: Lack of strict schema validation on clinical inputs, leading to corrupt or incomplete patient records.
* Unaudited Data Access: Missing centralized access filters to enforce authentication boundaries across private medical records.

This application resolves these issues by implementing stateless token-based authorization via JWT, strict DTO boundaries with Jakarta Bean Validation, and a clean layered architecture that decouples database persistence from API controllers.

---

## 3. Project Objectives

* Architect a production-ready RESTful backend using Java 21 and Spring Boot.
* Implement stateless user authentication using Spring Security and JSON Web Tokens (JJWT).
* Enforce password security using the BCrypt strong hashing algorithm.
* Expose secure CRUD APIs for patient records with input validation.
* Integrate relational database persistence using Spring Data JPA and Hibernate with MySQL.
* Establish clear separation of concerns across Controller, Service, Repository, DTO, and Entity layers.
* Provide automated unit and integration tests using JUnit 5 and Mockito.

---

## 4. Key Features

### User Authentication & Security
* User Registration: Secure onboarding of healthcare staff with validated email format and complex password requirements.
* BCrypt Encryption: Automatic one-way password hashing before persistence in MySQL.
* JWT Token Generation: Digitally signed HMAC-SHA tokens issued upon successful authentication.
* Request Authorization Filter: Custom `JwtAuthenticationFilter` intercepts HTTP requests, parses the `Authorization: Bearer <token>` header, validates token authenticity, and injects user context into Spring Security's SecurityContextHolder.

### Patient Record Management
* Patient Registration: Add new patient admissions with validated fields (name, age, gender, disease, address, phone number).
* Record Retrieval: Query individual patient records by unique identifier or list all registered patients.
* Patient Updates: Modify existing demographic and medical details while preserving record integrity.
* Patient Discharge / Deletion: Remove patient records from active persistence upon discharge.

### Architecture & Quality
* Layered Design: Strict isolation between Presentation (REST Controller), Business Logic (Service), and Data Access (Repository) layers.
* DTO Separation: `PatientDto` and `AuthRequest`/`AuthResponse` decouple public API schemas from internal database tables.
* Centralized Validation: Real-time constraint validation using `@Valid`, `@NotBlank`, `@Email`, and custom checks.

---

## 5. Technology Stack

| Category | Technology | Version | Purpose |
| :--- | :--- | :--- | :--- |
| Programming Language | Java (LTS) | 21 | Core programming language leveraging modern LTS features |
| Framework | Spring Boot | 3.x / 4.x | Rapid application scaffolding and embedded server management |
| Security | Spring Security | 6.x | Security filter chain, authentication manager, password encoder |
| Token Management | JJWT (Java JWT) | 0.12.6 | Generating, signing, and parsing JSON Web Tokens |
| Persistence | Spring Data JPA / Hibernate | 3.x | Object-Relational Mapping (ORM) and repository abstractions |
| Database | MySQL | 8.0+ | Relational data persistence for users and patient records |
| Validation | Jakarta Validation API | 3.0 | Declarative input validation annotations |
| Utilities | Project Lombok | Latest | Boilerplate reduction for entity models and DTOs |
| Build Tool | Apache Maven | 3.9+ | Dependency management, compilation, and packaging |
| Testing | JUnit 5 & Mockito | Latest | Automated unit testing and mock verification |

---

## 6. System Architecture

The following diagram illustrates the request lifecycle through the security filter chain down to the persistence layer:

```mermaid
flowchart TD
    Client["Client / Postman / Frontend"]
    
    subgraph SecurityPipeline["Security & Filter Chain"]
        AuthFilter["JwtAuthenticationFilter"]
        SecConfig["SecurityConfig / SecurityContext"]
        JwtSvc["JwtService (HMAC Validation)"]
    end
    
    subgraph ApplicationLayers["Spring Boot Application"]
        AuthController["AuthController (/api/auth)"]
        PatientController["PatientController (/api/patients)"]
        AuthService["AuthService"]
        PatientService["PatientService"]
        UserRepo["UserRepository"]
        PatientRepo["PatientRepository"]
    end
    
    subgraph Storage["Persistence Layer"]
        MySQL[("MySQL Database (hospital_db)")]
    end
    
    Client -->|1. POST /api/auth/login| AuthController
    AuthController --> AuthService
    AuthService --> UserRepo
    AuthService --> JwtSvc
    JwtSvc -->|Returns Bearer Token| Client
    
    Client -->|2. HTTP Request + Bearer Token| AuthFilter
    AuthFilter --> JwtSvc
    AuthFilter --> SecConfig
    SecConfig -->|Authenticated Context| PatientController
    PatientController --> PatientService
    PatientService --> PatientRepo
    PatientRepo --> MySQL
```

### Authentication & Token Validation Sequence

```mermaid
sequenceDiagram
    autonumber
    actor Client
    participant AuthFilter as JwtAuthenticationFilter
    participant JwtService as JwtService
    participant Controller as PatientController
    participant Service as PatientService
    participant Repo as PatientRepository
    participant DB as MySQL Database

    Client->>AuthFilter: GET /api/patients (Header: Authorization Bearer token)
    AuthFilter->>JwtService: extractEmail(token)
    JwtService-->>AuthFilter: email
    AuthFilter->>JwtService: isTokenValid(token, userDetails)
    JwtService-->>AuthFilter: true
    AuthFilter->>Controller: Forward request to endpoint
    Controller->>Service: getAllPatients()
    Service->>Repo: findAll()
    Repo->>DB: SELECT * FROM patients
    DB-->>Repo: ResultSet
    Repo-->>Service: List<Patient>
    Service-->>Controller: List<PatientDto>
    Controller-->>Client: 200 OK + JSON Array
```

---

## 7. Complete Directory Structure

```text
HospitalManagementSystem/
├── .gitattributes
├── .gitignore
├── mvnw
├── mvnw.cmd
├── pom.xml
├── README.md
├── .mvn/
│   └── wrapper/
│       └── maven-wrapper.properties
└── src/
    ├── main/
    │   ├── java/
    │   │   └── com/
    │   │       └── example/
    │   │           └── hms/
    │   │               ├── HospitalManagementSystemApplication.java
    │   │               ├── config/
    │   │               │   ├── JwtAuthenticationFilter.java
    │   │               │   ├── JwtService.java
    │   │               │   └── SecurityConfig.java
    │   │               ├── controller/
    │   │               │   ├── AuthController.java
    │   │               │   └── PatientController.java
    │   │               ├── dto/
    │   │               │   ├── AuthRequest.java
    │   │               │   ├── AuthResponse.java
    │   │               │   └── PatientDto.java
    │   │               ├── entity/
    │   │               │   ├── Patient.java
    │   │               │   ├── Role.java
    │   │               │   └── User.java
    │   │               ├── repository/
    │   │               │   ├── PatientRepository.java
    │   │               │   └── UserRepository.java
    │   │               └── service/
    │   │                   ├── AuthService.java
    │   │                   └── PatientService.java
    │   └── resources/
    │       └── application.properties
    └── test/
        └── java/
            └── com/
                └── example/
                    └── hms/
                        ├── HospitalManagementSystemApplicationTests.java
                        ├── config/
                        │   ├── JwtAuthenticationFilterTest.java
                        │   ├── JwtServiceTest.java
                        │   └── SecurityConfigTest.java
                        ├── controller/
                        │   ├── AuthControllerTest.java
                        │   └── PatientControllerTest.java
                        ├── dto/
                        │   ├── AuthRequestTest.java
                        │   ├── AuthResponseTest.java
                        │   └── PatientDtoTest.java
                        ├── entity/
                        │   ├── EntityTest.java
                        │   ├── PatientTest.java
                        │   ├── RoleTest.java
                        │   └── UserTest.java
                        ├── repository/
                        │   ├── PatientRepositoryTest.java
                        │   └── UserRepositoryTest.java
                        └── service/
                            ├── AuthServiceTest.java
                            └── PatientServiceTest.java
```

---

## 8. REST API Reference

Base URL: `http://localhost:8080`

### A. Authentication Endpoints (Public)

#### 1. Register User
* Method: `POST`
* Endpoint: `/api/auth/register`
* Headers: `Content-Type: application/json`
* Request Body:
```json
{
  "email": "doctor@hospital.com",
  "password": "Password@123"
}
```
* Response Status: `201 Created`
* Response Body:
```text
User registered successfully
```

#### 2. User Login
* Method: `POST`
* Endpoint: `/api/auth/login`
* Headers: `Content-Type: application/json`
* Request Body:
```json
{
  "email": "doctor@hospital.com",
  "password": "Password@123"
}
```
* Response Status: `200 OK`
* Response Body:
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJkb2N0b3JAaG9zcGl0YWwuY29tIiwiZXhwIjoxNjk5OTk5OTk5fQ..."
}
```

---

### B. Patient Management Endpoints (Secured)

All patient endpoints require the `Authorization` header:
`Authorization: Bearer <JWT_TOKEN>`

#### 1. Add New Patient
* Method: `POST`
* Endpoint: `/api/patients`
* Request Body:
```json
{
  "name": "John Doe",
  "age": 42,
  "gender": "Male",
  "disease": "Hypertension",
  "address": "452 Medical Enclave, City Center",
  "phoneNumber": "9876543210"
}
```
* Response Status: `201 Created`
* Response Body:
```json
{
  "id": 1,
  "name": "John Doe",
  "age": 42,
  "gender": "Male",
  "disease": "Hypertension",
  "address": "452 Medical Enclave, City Center",
  "phoneNumber": "9876543210"
}
```

#### 2. Retrieve All Patients
* Method: `GET`
* Endpoint: `/api/patients`
* Response Status: `200 OK`
* Response Body:
```json
[
  {
    "id": 1,
    "name": "John Doe",
    "age": 42,
    "gender": "Male",
    "disease": "Hypertension",
    "address": "452 Medical Enclave, City Center",
    "phoneNumber": "9876543210"
  }
]
```

#### 3. Retrieve Patient by ID
* Method: `GET`
* Endpoint: `/api/patients/{id}`
* Response Status: `200 OK`
* Response Body:
```json
{
  "id": 1,
  "name": "John Doe",
  "age": 42,
  "gender": "Male",
  "disease": "Hypertension",
  "address": "452 Medical Enclave, City Center",
  "phoneNumber": "9876543210"
}
```

#### 4. Update Patient Details
* Method: `PUT`
* Endpoint: `/api/patients/{id}`
* Request Body:
```json
{
  "name": "John Doe",
  "age": 43,
  "gender": "Male",
  "disease": "Hypertension - Controlled",
  "address": "789 Park View Road",
  "phoneNumber": "9876543210"
}
```
* Response Status: `200 OK`
* Response Body:
```json
{
  "id": 1,
  "name": "John Doe",
  "age": 43,
  "gender": "Male",
  "disease": "Hypertension - Controlled",
  "address": "789 Park View Road",
  "phoneNumber": "9876543210"
}
```

#### 5. Delete Patient Record
* Method: `DELETE`
* Endpoint: `/api/patients/{id}`
* Response Status: `200 OK`
* Response Body:
```text
Patient deleted successfully
```

---

## 9. Setup and Installation

### Prerequisites
* Java Development Kit (JDK): Version 21 LTS or compatible.
* MySQL Server: Version 8.0+ running on port 3306.
* Git: Version 2.30+.
* Postman or cURL for endpoint verification.

### Database Setup
Log in to MySQL and create the required schema:
```sql
CREATE DATABASE hospital_db;
```

### Clone and Configure
1. Clone the repository:
```bash
git clone https://github.com/ashishsrivastava1712/HospitalManagementSystem.git
cd HospitalManagementSystem
```

2. Switch to the development branch:
```bash
git checkout develop
```

3. Update database credentials in `src/main/resources/application.properties` if needed:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/hospital_db
spring.datasource.username=root
spring.datasource.password=your_password
```

### Build the Application
```bash
# On Linux / macOS
./mvnw clean install

# On Windows (PowerShell / Command Prompt)
.\mvnw.cmd clean install
```

### Run the Application
```bash
# On Linux / macOS
./mvnw spring-boot:run

# On Windows
.\mvnw.cmd spring-boot:run
```
The server will initialize on port 8080.

---

## How to Clone, Set Up & Run (For Other Users)

Anyone cloning this repository onto a new machine (reviewers, teammates, or contributors) can get up and running in a few minutes:

### 1. Check Prerequisites
- **Git** (`git --version`)
- **JDK 21 LTS** (`java -version`)
- **MySQL 8.0+** running on `localhost:3306` (`mysql --version`)
- *(Maven is bundled via `./mvnw` / `.\mvnw.cmd` — no separate Maven install required.)*

### 2. Clone the Repository
```bash
# Option A: HTTPS (recommended for quick cloning)
git clone https://github.com/ashishsrivastava1712/HospitalManagementSystem.git
cd HospitalManagementSystem

# Option B: SSH (if you have GitHub SSH keys configured)
git clone git@github.com:ashishsrivastava1712/HospitalManagementSystem.git
cd HospitalManagementSystem
```
*(If you plan to submit changes via Pull Request, click **Fork** on GitHub first and clone your forked repository URL instead.)*

### 3. Switch to the Code Branch (`develop`)
> **Important:** The default `main` branch contains only the project documentation (`README.md`). All application source code and automated tests live on the **`develop`** branch.

```bash
git fetch --all
git checkout develop
```

### 4. Configure Your Local Machine
1. Create the local MySQL schema on your machine:
   ```sql
   CREATE DATABASE IF NOT EXISTS hospital_db;
   ```
2. Open `src/main/resources/application.properties` and set **your own** local MySQL credentials and JWT secret:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/hospital_db
   spring.datasource.username=<YOUR_MYSQL_USERNAME>
   spring.datasource.password=<YOUR_MYSQL_PASSWORD>
   jwt.secret=<YOUR_BASE64_SECRET>
   ```
   *(Never commit personal credentials back to Git.)*

### 5. Run Tests & Start the Application
```bash
# 1. Run the automated JUnit 5 & Mockito unit tests
# Windows
.\mvnw.cmd test
# macOS / Linux
./mvnw test

# 2. Start the Spring Boot server on http://localhost:8080
# Windows
.\mvnw.cmd spring-boot:run
# macOS / Linux
./mvnw spring-boot:run
```
**IDE Setup (IntelliJ IDEA / Eclipse / VS Code):** Import as a Maven project (`pom.xml`), select JDK 21, and run `com.example.hms.HospitalManagementSystemApplication`.

**Verify:** Call `POST http://localhost:8080/api/auth/register` and `POST http://localhost:8080/api/auth/login` to obtain a JWT, then query `GET http://localhost:8080/api/patients` with `Authorization: Bearer <token>`.

### 6. Common First-Time Setup Tips
- **Don't see `src/` after cloning?** Run `git checkout develop` — you are still on the documentation-only `main` branch.
- **Port conflict (`8080` or `5173` already in use)?** Stop the process occupying the port or override the port locally before starting.
- **Permission error on `./mvnw` (macOS/Linux)?** Run `chmod +x mvnw` once before executing `./mvnw`.

---

## How to Start the Application

Follow these step-by-step instructions to start the **Hospital Management System** REST API locally:

### Step 1: Clone & Switch to the Code Branch (`develop`)
```bash
git clone https://github.com/ashishsrivastava1712/HospitalManagementSystem.git
cd HospitalManagementSystem
git checkout develop
```

### Step 2: Start MySQL & Create the Database
Ensure MySQL 8.0+ is running on `localhost:3306`, then create the database:
```sql
CREATE DATABASE IF NOT EXISTS hospital_db;
```
Update `src/main/resources/application.properties` if your MySQL username/password differs from `root` / `root`.

### Step 3: Start the Spring Boot Server
**Option A — Using Maven Wrapper (Recommended):**
```bash
# Windows (PowerShell / Command Prompt)
.\mvnw.cmd spring-boot:run

# macOS / Linux
./mvnw spring-boot:run
```

**Option B — Build & Run Executable JAR:**
```bash
# Windows
.\mvnw.cmd clean package -DskipTests
java -jar target\HospitalManagementSystem-0.0.1-SNAPSHOT.jar

# macOS / Linux
./mvnw clean package -DskipTests
java -jar target/HospitalManagementSystem-0.0.1-SNAPSHOT.jar
```

**Option C — From IntelliJ IDEA / Eclipse:**
Open `src/main/java/com/example/hms/HospitalManagementSystemApplication.java` and run `main()`.

### Step 4: Verify the Application is Running
The server starts on **`http://localhost:8080`**. Register a user and log in to receive a JWT:
```bash
curl -X POST http://localhost:8080/api/auth/register ^
  -H "Content-Type: application/json" ^
  -d "{\"email\":\"doctor@hospital.com\",\"password\":\"Password@123\"}"
```
Then use the token returned by `POST /api/auth/login` in the `Authorization: Bearer <token>` header to access `/api/patients`.

---

## 10. Automated Testing

The codebase includes comprehensive unit tests verifying controller mocking, JWT generation, password encryption, repository persistence, and service logic.

### Run All Tests
```bash
# On Windows
.\mvnw.cmd test

# On Linux / macOS
./mvnw test
```

### Test Suite Structure
Every Java source file under `src/main/java` has a corresponding unit test file under `src/test/java` following the exact same package hierarchy (17 test classes covering all layers):

* `HospitalManagementSystemApplicationTests`: Verifies Spring Boot application context startup.
* `AuthControllerTest` and `PatientControllerTest`: Validate registration, login, and patient CRUD endpoints using Mockito test doubles.
* `AuthRequestTest`, `AuthResponseTest`, and `PatientDtoTest`: Verify DTO constructors, getters/setters, and Jakarta Bean Validation positive/negative constraints (`@NotBlank`, `@Email`, `@Min`).
* `EntityTest`, `PatientTest`, `RoleTest`, and `UserTest`: Validate JPA entities, Lombok builders, mutators, and `Role` enum lookup/error handling.
* `JwtServiceTest`, `JwtAuthenticationFilterTest`, and `SecurityConfigTest`: Test JWT generation, claim extraction, signature/filter validation, and BCrypt password encoding.
* `PatientRepositoryTest` and `UserRepositoryTest`: Verify Spring Data JPA persistence, lookup queries, updates, and deletions.
* `PatientServiceTest` and `AuthServiceTest`: Complete business logic verification isolating database dependencies.

---

## 11. Future Roadmap

1. Role-Based Access Control (RBAC): Differentiate privileges between DOCTOR, NURSE, and ADMIN roles.
2. Appointment Scheduling Module: Associate appointments with doctor schedules and patient records.
3. Billing and Invoicing: Track medical procedures, insurance claims, and payment receipts.
4. OpenAPI 3 / Swagger Documentation: Add interactive documentation via SpringDoc.
5. Audit Logging: Store history of patient record modifications with timestamp and modified-by metadata.

---

## 12. Author Information

Ashish Srivastava  
GitHub: https://github.com/ashishsrivastava1712  
Email: isroasaws@gmail.com  
Repository: https://github.com/ashishsrivastava1712/HospitalManagementSystem
