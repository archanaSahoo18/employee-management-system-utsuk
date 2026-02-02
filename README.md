Employee Management System
------------------------------
Spring Boot • MySQL • RabbitMQ • Docker

A backend Employee Management System with Leave Workflow, Role-Based Security, Pagination & Sorting, and RabbitMQ Notifications, built using Spring Boot and Docker.

📌 Features
--------------
👨‍💼 Employee Management

Create, view, update, delete employees

Pagination (10 records per page)

Sorting by any field

Filter employees by department

🏢 Department Management

Create departments (ADMIN only)

View departments (ADMIN & USER)

View employees of a department

🏖 Leave Management

Employees can apply for leave

Leave status: PENDING / APPROVED / REJECTED

ADMIN can approve/reject leave

View employee leave history

🔐 Security
---------------
Spring Security with Basic Authentication

Role-based access:

ADMIN → manage departments, approve/reject leaves

USER → view data, apply leave

🔔 RabbitMQ Notifications
--------------------------
Notification on employee creation

Notification on leave status change

⚠️ Error Handling & Validation

DTO-based validation
-------------------------
Centralized exception handling using @RestControllerAdvice

Clean JSON error responses

🏗 Architecture Overview
--------------------------
Controller → Service → Repository → Database
                     ↓
                 RabbitMQ


Controllers handle REST APIs

Services contain business logic

Repositories use Spring Data JPA

RabbitMQ handles asynchronous notifications

MySQL stores application data

🧰 Tech Stack
=================
Java 17

Spring Boot

Spring Data JPA

Spring Security

RabbitMQ

MySQL

Docker & Docker Compose

Maven

🔐 Security Roles
----------------------
Role	Permissions
ADMIN	Create departments, approve/reject leave, full access
USER	View data, apply leave
Credentials (for testing)
ADMIN → admin / admin123
USER  → user / user123

🚀 Running the Application (Without Docker)
---------------------------------------
1️⃣ Build the project
mvn clean package -DskipTests

2️⃣ Run the application
java -jar target/employee-management-system.jar


Application runs at:
======================

http://localhost:8080

🐳 Running with Docker
1️⃣ Build JAR
mvn clean package -DskipTests

2️⃣ Start services
docker-compose up --build

Services
Service	URL
Application	http://localhost:8080

RabbitMQ Console	http://localhost:15672

MySQL	localhost:3306

RabbitMQ credentials:

username: guest
password: guest

📡 API Endpoints
============================
Department APIs
----------------------
POST   /api/departments               (ADMIN)
GET    /api/departments               (ADMIN, USER)
GET    /api/departments/{id}
GET    /api/departments/{id}/employees

Employee APIs
POST   /api/employees                 (ADMIN)
GET    /api/employees?page=0&sortBy=fullName
GET    /api/employees/{id}
PUT    /api/employees/{id}
DELETE /api/employees/{id}

Leave APIs
POST /api/employees/{employeeId}/leaves
GET  /api/employees/{employeeId}/leaves
PUT  /api/leaves/{leaveId}/status?status=APPROVED|REJECTED

🧪 API Testing
---------------------

All APIs tested using Postman

Collection exported as:
..........................
Employee-Management-System-Utsuk.postman_collection.json

🔔 RabbitMQ Message Flow
---------------------------
Employee Creation
Welcome Archana Sahoo
Employee ID: 1
Department: Engineering
Email: archana@company.com

Leave Status Update
Leave Status Updated
Employee: Archana Sahoo
Leave ID: 1
From: 2026-02-10
To: 2026-02-12
Status: APPROVED

🐞 Troubleshooting
----------------------
RabbitMQ Host Issue

Local run:

spring.rabbitmq.host=localhost


Docker:

spring.rabbitmq.host=rabbitmq

MySQL Foreign Key Issue
----------------------
Delete tables in order:

DELETE FROM leave_requests;
DELETE FROM employees;
DELETE FROM departments;

📄 Deliverables
------------------
Source Code

Dockerfile & docker-compose.yml

README.md

Postman Collection

Database schema

👩‍💻 Author
-----------
Archana Sahoo

Java Backend Developer
