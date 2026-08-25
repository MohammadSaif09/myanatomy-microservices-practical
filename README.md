# Microservices Practical Hands-on

This repository contains solutions for:

1. Service-to-Service REST Communication
2. API Gateway Routing

## Question 1

### Services

Customer Service - 8081
Payment Service - 8082

### Customer API

GET /api/customers/C101

### Payment API

GET /api/payments/validate/C101

### Expected Result

Customer C101 is eligible for payment

### Architecture

Client
|
v
Payment Service :8082
|
| RestClient
v
Customer Service :8081


## Question 2

### Services

Student Service - 8081
Course Service - 8082
API Gateway - 8080

### Gateway Routes

/api/students/** → Student Service :8081

/api/courses/** → Course Service :8082

### Student API

GET /api/students/S101

### Course API

GET /api/courses/C101

### Final Tests

http://localhost:8080/api/students/S101

http://localhost:8080/api/courses/C101

## Technologies

- Java
- Spring Boot
- Spring Web
- Spring RestClient
- Spring Cloud Gateway Server Web MVC
- Maven