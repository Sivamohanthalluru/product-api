# 🛒 Product API — Production-Ready Spring Boot Backend

**Zest India Technical Assignment — Java Backend Developer**

A secure, scalable **RESTful Product Management API** built using **Java 17 + Spring Boot 3**, following clean architecture principles, JWT authentication, and containerized deployment using Docker.

This project demonstrates real-world backend engineering practices including role-based access control, stateless security, database integration, and production-style configuration.

---

# 🚀 Tech Stack

### 🔧 Backend

* Java 17
* Spring Boot 3
* Spring Data JPA (Hibernate)
* Maven

### 🔐 Security

* Spring Security
* JWT Authentication
* Refresh Token Mechanism
* Role-Based Access Control (USER / ADMIN)

### 🗄 Database

* MySQL 8
* HikariCP Connection Pool

### 📦 DevOps

* Docker
* Docker Compose
* Swagger OpenAPI Documentation

---

# ✨ Key Features

✔ Full CRUD operations for Products
✔ JWT-based authentication & authorization
✔ Refresh Token implementation
✔ Role-based endpoint protection
✔ Swagger API documentation
✔ Dockerized microservice-style setup
✔ Production-ready configuration

---

# 🔐 Security Architecture

This application uses **stateless authentication** with JWT tokens.

### Authentication Flow

1. User calls `/api/v1/auth/login`
2. Access Token + Refresh Token generated
3. Requests include `Authorization: Bearer <token>`
4. `JwtFilter` validates token and injects security context

### Roles

* **USER**

  * Can view products
* **ADMIN**

  * Full CRUD access

---

# 📌 API Endpoints

## 🔓 Public APIs

```
POST /api/v1/auth/login
POST /api/v1/auth/refresh
```

## 👤 USER + ADMIN

```
GET /api/v1/products
```

## 👑 ADMIN Only

```
POST   /api/v1/products
PUT    /api/v1/products/{id}
DELETE /api/v1/products/{id}
```

---

# ▶️ Run Locally

### 1️⃣ Build Project

```
mvn clean install
```

### 2️⃣ Start Spring Boot

```
mvn spring-boot:run
```

Swagger UI:

```
http://localhost:8080/swagger-ui/index.html
```

---

# 🐳 Run with Docker (Recommended)

### Start MySQL + API

```
docker compose up --build
```

Services:

* Spring Boot API → http://localhost:8080
* MySQL Database → localhost:3307

---

# 🔑 Sample Login

```
POST /api/v1/auth/login?username=admin
POST /api/v1/auth/login?username=siva
```

Response:

```
accessToken|refreshToken
```

Use Access Token in Swagger:

```
Authorization: Bearer <token>
```

---

# 🧪 Testing & Documentation

Interactive Swagger documentation included:

```
/swagger-ui/index.html
```

Suggested Screenshots for Reviewers:

* Login API success
* Authorized Swagger session
* Product GET with JWT
* Admin Product POST

---

# 📂 Project Structure

```
src/main/java
 ├── controller
 ├── service
 ├── repository
 ├── entity
 ├── security
 │     ├── JwtUtil
 │     ├── JwtFilter
 │     └── SecurityConfig
```

Architecture follows layered backend design:

Controller → Service → Repository → Database

---

# 🧠 Engineering Highlights

* Stateless JWT authentication (no session storage)
* Role-based authorization using Spring Security
* Clean dependency injection with Lombok
* Production-style Docker deployment
* Secure secret key generation
* Token expiration validation

---

# 👨‍💻 Author

**Siva Mohan Krishna Thalluru**
Java Backend Developer | Spring Boot | Microservices

GitHub:
https://github.com/Sivamohanthalluru

---

# ⭐ Notes for Reviewers

This project was implemented as a **production-style backend service** rather than a minimal assignment solution.
Extra improvements include:

✔ Refresh Token Flow
✔ Dockerized Environment
✔ Secure JWT Role Claims
✔ Clean Security Filter Chain

Thank you for reviewing 🙌
