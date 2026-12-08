# Nadin

Nadin is a Java backend application built with Spring Boot.

## Technology Stack

-   Java 21
-   Spring Boot 4.1.3
-   Spring Web MVC for REST APIs
-   Spring Data JPA for persistence
-   Liquibase for database schema migrations
-   H2 database for runtime development/testing
-   Jakarta Bean Validation for request validation
-   Spring AOP
-   Lombok
-   SpringDoc OpenAPI for API documentation

## Project Structure

The application is organized by feature. Each feature groups the code
related to that part of the application rather than separating all
classes into global technical layers.

Common application concerns, such as configuration and global exception
handling, are kept in shared packages. `GlobalExceptionHandler`
centralizes API exception handling.

## API Documentation

SpringDoc generates the OpenAPI specification from the application's
controllers and models.

When the application is running:

-   Swagger UI: `http://localhost:8080/swagger-ui.html`
-   OpenAPI JSON: `http://localhost:8080/v3/api-docs`

## Database Migrations

Liquibase manages database schema changes through changelog files.
Database changes should be added as new migrations rather than applied
manually.
