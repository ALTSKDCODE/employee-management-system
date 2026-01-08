# 🚀 Employee Management System (EMS) – Backend

A robust, enterprise-grade **RESTful API** built with **Spring Boot 3**, designed to manage employee data securely and efficiently.  
This backend system implements **stateless authentication**, **role-based authorization**, and **automated API documentation**, following modern Java and enterprise best practices.

---

## 🌟 Key Highlights

- **Stateless Security**  
  JSON Web Tokens (JWT) for secure, scalable authentication.

- **Role-Based Access Control (RBAC)**
    - `ROLE_ADMIN` → Full CRUD access
    - `ROLE_USER` → Read-only access

- **Modern Java Standards**  
  Built using **Java 17** and **Spring Boot 3.x (Jakarta EE)**.

- **Data Integrity & Validation**  
  Server-side validation using **Jakarta Bean Validation**.

- **API Documentation**  
  Fully documented APIs using **OpenAPI 3 (Swagger UI)**.

- **Reliable & Testable**  
  Core business logic tested with **JUnit 5** and **Mockito**.

---

## 🛠 Tech Stack

| Layer          | Technology |
|---------------|-----------|
| Framework     | Spring Boot 3.x, Spring Security |
| Language      | Java 17 |
| Persistence   | Spring Data JPA, Hibernate |
| Database      | MySQL 8.0 |
| Security      | JWT, BCrypt Password Hashing |
| Testing       | JUnit 5, Mockito, AssertJ |
| Documentation | SpringDoc OpenAPI (Swagger UI) |

---

## ⚙️ Installation & Setup

### ✅ Prerequisites

- JDK 17 installed
- Maven 3.8+ installed
- MySQL Server running

---

### 1️⃣ Database Configuration

Create the database and initialize roles:

```sql
CREATE DATABASE ems_db;
USE ems_db;

INSERT INTO roles (name) VALUES ('ROLE_USER'), ('ROLE_ADMIN');
```

---

### 2️⃣ Update Application Properties

Edit the file below: src/main/resources/application.properties

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/ems_db
spring.datasource.username=your_username
spring.datasource.password=your_password
```

---

### 3️⃣ Build and Run the Application

``` bash
mvn clean install
mvn spring-boot:run
```

---

## 📡 API Reference

### 🔐 Authentication

| Method | Endpoint | Description |
| :--- | :--- | :--- |
| `POST` | `/api/auth/register` | Register a new user account |
| `POST` | `/api/auth/login` | Authenticate user & receive JWT token |

---

### 👥 Employees

| Method | Endpoint | Access | Description |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/employees` | Authenticated Users | Fetch all employee records |
| `POST` | `/api/employees` | **Admin Only** | Create a new employee |
| `DELETE` | `/api/employees/{id}` | **Admin Only** | Delete an employee by ID |

---

## 🧪 Testing with Postman

To access protected employee routes, follow these steps:

1. **Register a user**
    - Send a `POST` request to `/api/auth/register` with your credentials.
2. **Login**
    - Send a `POST` request to `/api/auth/login`.
3. **Copy the Token**
    - Copy the `accessToken` string returned in the response.
4. **Set Authorization in Postman**
    - Go to the **Authorization** tab.
    - Select **Bearer Token** from the Type dropdown.
    - Paste the JWT token into the field.
5. **Access Protected Endpoints**
    - You can now successfully call the `/api/employees` endpoints.

---

## 📄 API Documentation (Swagger)

Once the application is running, you can access the interactive Swagger UI at:
👉 [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)

---

## 👤 Author

**Sudeep Kumar Dalei**
* **GitHub:** [@ALTSKDCODE](https://github.com/ALTSKDCODE)
* **LinkedIn:** [sudeep-dalei-4250692a0](http://www.linkedin.com/in/sudeep-dalei-4250692a0)




