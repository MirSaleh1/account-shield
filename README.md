# 🔒 Account-Shield — JWT Authentication & Account Security Backend

**Account-Shield** is a role-based authentication and account security backend built with **Java 17**, **Spring Boot**, **Spring Security**, and **JJWT**, providing separate public authentication, user profile, and admin management APIs.

---

## ✨ Key Features

* **Stateless JWT Auth (`AuthController`):** User registration, login, and refresh token endpoints powered by `JwtUtil` and `JwtAuthenticationFilter`.
* **Role-Based Access Control:** Separate user (`UserController`, `UserService`) and administrator (`AdminController`, `AdminService`) layers enforced via Spring Security and `Authority`.
* **Profile Management:** Authenticated users can view and update their profile (`UpdateProfileRequest`, `UserResponse`).
* **Clean Architecture & Global Exception Handling:** `UserMapper`, `BusinessException`, `ExceptionConstants`, `ExceptionResponse`, and `GlobalExceptionHandler`.
* **Interactive API Docs:** Full Swagger / OpenAPI 3 documentation.

---

## 🛠️ Tech Stack

| Layer | Technology |
|---|---|
| **Language & Framework** | Java 17, Spring Boot, Spring Web, Spring Security, JJWT |
| **Database & Docs** | PostgreSQL, Spring Data JPA, Springdoc OpenAPI 3 (Swagger UI), Lombok |
| **Infrastructure** | Docker Compose |

---

## 📂 Project Structure

```text
AccountShield/src/main/java/accountshield/
├── controller/   # AuthController, UserController, AdminController
├── entity/       # User, Authority
├── exception/    # BusinessException, ExceptionConstants, ExceptionResponse, GlobalExceptionHandler
├── mapper/       # UserMapper
├── model/        # Register/Login/Token/UpdateProfile Requests & Responses
├── repository/   # UserRepository
├── security/     # SecurityConfig, ApplicationConfig, JwtAuthenticationFilter, JwtUtil
└── service/      # AuthService, AuthServiceImpl, UserService, AdminService
```

---

## 🚀 Getting Started

### 1. Start PostgreSQL
```bash
cd AccountShield
docker compose up -d
```

### 2. Run the Application
```bash
./mvnw spring-boot:run
```

### 3. Open Swagger UI
```text
http://localhost:8080/swagger-ui/index.html
```
