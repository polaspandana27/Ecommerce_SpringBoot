# E-Commerce Application – Spring Boot

## Project Overview
A backend E-Commerce REST API application developed using Java and Spring Boot. The application provides user management, product management, role-based access and secure authentication using JWT.

## Technologies Used
- Java
- Spring Boot
- Spring Data JPA
- Spring Security
- JWT (JSON Web Token)
- MySQL
- Maven
- REST API

## Features

### 1. User Management
- User registration and management.
- Role-based access for Admin, Customer and Vendor.
- Password encryption.

### 2. Authentication and Security
- JWT-based authentication.
- Spring Security integration.
- Role-based authorization.
- JWT authentication filter.

### 3. Product Management
- Product management through REST APIs.
- Product repository and service layers.
- Input validation.

### 4. Exception Handling
- Global exception handling.
- Validation error handling.
- Custom error responses.

## Project Structure

```text
src/main/java/com/example/ecommerce/
│
├── config/
│   ├── JwtAuthenticationFilter.java
│   ├── JwtService.java
│   └── SecurityConfig.java
│
├── controller/
│   ├── AdminController.java
│   ├── CustomerController.java
│   ├── ProductController.java
│   └── VendorController.java
│
├── entity/
│   ├── Customer.java
│   ├── Product.java
│   ├── User.java
│   └── Vendor.java
│
├── Repo/
├── service/
└── exception/

src/main/resources/
└── application.properties
```

## Prerequisites
- Java JDK
- Maven
- MySQL
- STS or any Java IDE

## How to Run the Project

1. Clone the repository.

```bash
git clone https://github.com/polaspandana27/Ecommerce_SpringBoot.git
```

2. Open the project in STS.

3. Configure your MySQL database and application properties.

4. Update database credentials using your local configuration. Do not commit passwords or JWT secrets.

5. Run the application as a Spring Boot application.

## Repository

GitHub: https://github.com/polaspandana27/Ecommerce_SpringBoot

## Author

Pola Spandana
