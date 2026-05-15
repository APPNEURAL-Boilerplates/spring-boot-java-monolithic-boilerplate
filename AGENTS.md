# Codex instructions

This repository is a Spring Boot modular monolith boilerplate.

## Rules

- Keep this as one deployable application unless explicitly asked to split services.
- Add new business features under `src/main/java/com/example/monolith/modules/<feature>`.
- Prefer this internal structure for each feature:
  - `controller`
  - `service`
  - `repository`
  - `dto`
  - `model`
- Keep HTTP concerns in controllers.
- Keep business rules in services.
- Keep persistence details behind repository interfaces.
- Use constructor injection.
- Use records for DTOs where practical.
- Use `jakarta.validation` annotations for request validation.
- Return API payloads using `ApiResponse` and `ErrorResponse`.
- Do not log secrets or sensitive user data.
- Run `mvn test` before finalizing changes.

## Useful commands

```bash
mvn spring-boot:run
mvn test
mvn clean package
java -jar target/spring-boot-java-monolithic-boilerplate-0.1.0.jar
```
