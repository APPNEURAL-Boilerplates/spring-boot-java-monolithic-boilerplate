# Spring Boot Monolithic Boilerplate

A production-friendly **Spring Boot modular monolith** boilerplate.

It is one deployable application, organized by feature modules so it can grow without turning into a messy layered monolith.

## Stack

- Java 21
- Spring Boot 4.0.6
- Maven
- Spring Web MVC
- Spring Validation
- Spring Actuator
- Springdoc OpenAPI
- JUnit 5 + Spring Boot Test + MockMvc
- Docker

## Structure

```txt
spring-boot-java-monolithic-boilerplate/
├─ src/
│  ├─ main/
│  │  ├─ java/com/example/monolith/
│  │  │  ├─ MonolithApplication.java
│  │  │  ├─ common/
│  │  │  │  ├─ api/
│  │  │  │  ├─ error/
│  │  │  │  └─ web/
│  │  │  ├─ config/
│  │  │  └─ modules/
│  │  │     ├─ health/
│  │  │     ├─ root/
│  │  │     └─ users/
│  │  └─ resources/
│  │     └─ application.yml
│  └─ test/
│     ├─ java/com/example/monolith/
│     └─ resources/application-test.yml
├─ .env.example
├─ .gitignore
├─ AGENTS.md
├─ Dockerfile
├─ docker-compose.yml
├─ Makefile
├─ pom.xml
└─ README.md
```

## Architecture

This is a modular monolith:

```txt
controller → service → repository
```

Example users module:

```txt
modules/users/
├─ controller/UserController.java
├─ dto/CreateUserRequest.java
├─ dto/UpdateUserRequest.java
├─ dto/UserResponse.java
├─ model/User.java
├─ repository/UserRepository.java
├─ repository/InMemoryUserRepository.java
└─ service/UserService.java
```

## Requirements

- Java 21+
- Maven 3.6.3+

## Run locally

```bash
cp .env.example .env
mvn spring-boot:run
```

Open:

```txt
http://localhost:8080
http://localhost:8080/health
http://localhost:8080/api/v1/users
http://localhost:8080/api/v1/docs
```

## Test

```bash
mvn test
```

## HTTP request examples

You can run sample requests from `http/requests.http` in IntelliJ IDEA, VS Code REST Client, or a similar HTTP client.

## Package

```bash
mvn clean package
java -jar target/spring-boot-java-monolithic-boilerplate-0.1.0.jar
```

## Docker

```bash
docker compose up --build
```

## API routes

```txt
GET    /                         Root metadata
GET    /health                   Health check
GET    /api/v1/users             List users
POST   /api/v1/users             Create user
GET    /api/v1/users/{id}        Get user by ID
PATCH  /api/v1/users/{id}        Update user
DELETE /api/v1/users/{id}        Delete user
GET    /api/v1/docs              Swagger UI
GET    /api/v1/api-docs          OpenAPI JSON
GET    /actuator/health          Spring Boot Actuator health
```

## Example request

```bash
curl -X POST http://localhost:8080/api/v1/users \
  -H "content-type: application/json" \
  -d '{"name":"Ada Lovelace","email":"ada@example.com"}'
```

## Response format

Success:

```json
{
  "success": true,
  "data": {},
  "requestId": "...",
  "timestamp": "2026-05-14T00:00:00Z"
}
```

Error:

```json
{
  "success": false,
  "error": {
    "code": "VALIDATION_ERROR",
    "message": "Validation failed",
    "details": []
  },
  "requestId": "...",
  "path": "/api/v1/users",
  "timestamp": "2026-05-14T00:00:00Z"
}
```

## Environment variables

See `.env.example`.

Important variables:

```txt
APP_NAME
APP_VERSION
APP_ENV
PORT
SPRING_PROFILES_ACTIVE
CORS_ALLOWED_ORIGINS
```

Do not commit real secrets. Use environment variables, your deployment platform secret manager, Docker secrets, Kubernetes secrets, or a dedicated secret manager.

## Adding a new module

Create a new package:

```txt
src/main/java/com/example/monolith/modules/orders/
```

Recommended layout:

```txt
orders/
├─ controller/
├─ dto/
├─ model/
├─ repository/
└─ service/
```

Keep the app monolithic: do not create network calls between internal modules unless the feature truly needs an external system boundary.

## Database note

The users module uses an in-memory repository so the app runs immediately.

For a real project, replace `InMemoryUserRepository` with one of:

- Spring Data JPA + PostgreSQL
- Spring JDBC
- jOOQ
- MongoDB
- Redis-backed repository

Keep `UserRepository` as the interface so the service layer does not care about persistence details.
