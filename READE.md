# Spring Boot User CRUD REST API

This project is a RESTful User Management API built using Spring Boot, following standard backend architecture and clean coding practices.

It provides complete CRUD functionality for managing users:

- Create user
- Retrieve user by ID
- Retrieve all users
- Update existing user
- Delete user

The application is structured using a layered architecture:

- Controller layer – handles REST endpoints
- Service layer – contains business logic
- Repository layer – handles data access
- DTO layer – used for request validation
- Exception layer – centralized exception handling

Key features:

- REST API development using Spring Boot
- Request validation using Jakarta Bean Validation
- Global exception handling using @ControllerAdvice
- Clean layered architecture
- Swagger integration for API documentation and testing
- Unit testing using JUnit
- Maven project structure

Tech stack used:

- Java 17
- Spring Boot
- Spring Web
- Maven
- Swagger / OpenAPI
- JUnit

Swagger UI:

http://localhost:8080/swagger-ui/index.html

This project demonstrates backend API design, layered architecture, validation, and exception handling using Spring Boot.