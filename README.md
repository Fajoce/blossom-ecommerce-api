# Blossom Ecommerce Platform

Full Stack Ecommerce application developed as a technical assignment.

The solution is divided into:

- Backend API: Java 21 + Spring Boot 3
- Frontend UI: React 19 + TypeScript + Vite

The application allows users to authenticate, manage products, create orders and review order history.

---

# Architecture Overview

## Backend

The backend follows Clean Architecture principles, separating responsibilities into different layers:
src/main/java/com/blossom/ecommerce

├── domain
│   ├── model
│   └── exceptions
│
├── application
│   ├── usecases
│   ├── services
│   └── dto
│
├── infrastructure
│   ├── persistence
│   ├── entities
│   ├── repositories
│   └── security
│
└── presentation
└── controllers

### Main principles applied:

- Separation of concerns
- Dependency inversion
- Domain-driven design approach
- Repository Pattern
- DTO mapping
- Service layer isolation

---

# Backend Technologies

- Java 21
- Spring Boot 3
- Spring Security
- JWT Authentication
- Spring Data JPA
- Hibernate ORM
- PostgreSQL
- Flyway Database Migration
- Maven

---

# Backend Features

## Authentication

- User registration
- Login with JWT
- Protected endpoints
- Role-based authorization

Roles:

- ADMIN
- CUSTOMER

---

## Product Management

Implemented operations:

- Create products
- Update products
- Delete products
- Search products
- Filter by:
  - Name
  - Category
  - Price range

---

## Order Management

Implemented operations:

- Create orders
- Validate product stock
- Calculate order totals
- Retrieve user order history

---

# Frontend

The frontend was developed using:

- React 19
- TypeScript
- Vite
- Redux Toolkit
- React Router
- Material UI

Architecture:


src

├── app
│   ├── store
│   └── hooks
│
├── features
│   ├── auth
│   ├── products
│   ├── cart
│   └── orders
│
└── services

---

# Frontend Features

## Authentication

- Login screen
- JWT token management
- Protected routes

## Products

- Product listing
- Product search
- Product creation
- Product edition
- Product deletion

## Shopping Cart

- Add products
- Remove products
- Update quantities
- Automatic total calculation

## Orders

- Create order
- View order history

---

# Database

PostgreSQL database.

Main entities:

- User
- Role
- Category
- Product
- Order
- OrderItem

Database migrations are managed using Flyway.

---

# Running the Application

## Backend

Configure database:


spring.datasource.url=jdbc:postgresql://localhost:5432/ecommerce

Run:


./mvnw spring-boot:run

API:


http://localhost:8080
