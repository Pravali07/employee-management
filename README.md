# Employee Management API

A RESTful employee management application built with **Java, Spring Boot, Spring Data JPA, and MySQL**. The project is being developed as a hands-on way to learn Spring Boot backend development, database persistence, API design, and Spring Security with JWT authentication.

## Features

- Employee CRUD operations: create, list, retrieve, update, and delete employees.
- User registration and login endpoints.
- BCrypt password hashing and password verification.
- JWT access-token generation and request authentication.
- Spring Security filter-chain configuration with stateless session management.
- Request/response DTOs and Jakarta Bean Validation.
- Centralized exception handling.
- MySQL persistence using Spring Data JPA and Hibernate.
- Versioned database migrations with Flyway.
- Docker Compose configuration for a local MySQL database.

## Tech stack

- Java 21
- Spring Boot 4.1.2
- Spring Web MVC
- Spring Security
- Spring Data JPA / Hibernate
- MySQL 8.4
- Flyway
- JJWT 0.13.0
- Maven
- Docker Compose

## Prerequisites

- JDK 21 or later
- Docker and Docker Compose
- Git

## Getting started

### 1. Clone the repository

~~~bash
git clone https://github.com/Pravali07/employee-management.git
cd employee-management
~~~

### 2. Configure environment variables

Create a root-level **.env** file. Do not commit this file.

~~~dotenv
MYSQL_ROOT_PASSWORD=your_root_password
MYSQL_DATABASE=employee_management
MYSQL_USER=your_database_user
MYSQL_PASSWORD=your_database_password
JWT_TOKEN=your_base64_encoded_jwt_signing_secret
~~~

JWT_TOKEN must be a Base64-encoded random secret with sufficient length for the HMAC signing algorithm used by the application. Keep it private and never put it in source control.

### 3. Start MySQL

The Docker Compose file maps host port **3307** to the MySQL container's port **3306**.

~~~bash
docker compose --env-file .env -f docker/docker-compose.yml up -d
~~~

### 4. Run the application

The datasource configuration expects MySQL at **127.0.0.1:3307**. Flyway runs the versioned migrations on application startup, and Hibernate validates the resulting schema.

Make sure the environment variables from .env are available to the Spring Boot process. Spring Boot does not automatically load an arbitrary .env file in every run configuration; configure them in your IDE or shell.

Run with the Maven wrapper:

~~~bash
./mvnw spring-boot:run
~~~

On Windows:

~~~bat
mvnw.cmd spring-boot:run
~~~

The application starts on the default Spring Boot port, **8080**.

## API endpoints

### Authentication

| Method | Endpoint | Description | Access |
|---|---|---|---|
| POST | /auth/register | Register a user | Public |
| POST | /auth/login | Authenticate and receive a JWT access token | Public |

Example registration request:

~~~json
{
  "username": "jane",
  "email": "jane@example.com",
  "password": "ChangeMe123!"
}
~~~

Example login request:

~~~json
{
  "username": "jane",
  "password": "ChangeMe123!"
}
~~~

The login response contains an accessToken and tokenType. For JWT-authenticated requests, send the token in the HTTP header:

~~~http
Authorization: Bearer <access-token>
~~~

### Employees

| Method | Endpoint | Description | Access |
|---|---|---|---|
| GET | /employees | List employees | Authenticated |
| POST | /employees | Create an employee | Authenticated |
| GET | /employees/{id} | Get an employee by ID | Authenticated |
| PUT | /employees/{id} | Update an employee | Authenticated |
| DELETE | /employees/{id} | Delete an employee | Authenticated |

Employee creation uses a request body similar to:

~~~json
{
  "name": "Jane Doe",
  "email": "jane.doe@example.com"
}
~~~

## Security notes

- Passwords are hashed with BCrypt before being stored.
- JWTs are signed and have a configured expiration time.
- The JWT authentication filter validates bearer tokens and places authenticated user details in Spring Security's security context.
- The current security configuration is stateless and disables CSRF for this REST API.
- **Current implementation note:** HTTP Basic authentication is still enabled alongside JWT while the authentication flow is being developed and tested. The employee endpoints require authentication; registration and login are public.
- Use HTTPS when deploying outside a local development environment.
- Never commit database credentials, JWT signing secrets, or other environment-specific secrets.

## Project structure

~~~text
src/
  main/
    java/com/pravallika/employee_management/
      config/       # Password encoder and Spring Security configuration
      controller/   # Authentication and employee REST controllers
      dto/          # Request and response DTOs
      exception/    # Global exception handling
      filter/       # JWT authentication filter
      repository/   # Spring Data JPA repositories
      service/      # Employee, user, and JWT business logic
      Employee.java
      User.java
    resources/
      db/migration/ # Flyway SQL migrations
      application.properties
docker/
  docker-compose.yml
~~~

## Project status

This is an actively evolving learning project. Authentication and employee CRUD flows are implemented; automated test coverage and further security hardening are areas for continued development.
