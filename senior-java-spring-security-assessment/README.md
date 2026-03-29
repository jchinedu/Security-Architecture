# Senior Java Spring Boot Security Assessment

This project implements the take-home assessment as a multi-module Spring Boot application.

## Modules

- `core-security-starter` - reusable Spring Boot starter containing JWT authentication, exception handling, logging, and configuration properties.
- `sample-application` - example application that consumes the starter.

## Features

- Username/password authentication
- BCrypt password hashing
- JWT generation with `userId`, `username`, `roles`, and expiry
- JWT validation via reusable filter inside the starter
- Role-based authorization
- Reusable common error response format
- 401 and 403 handling
- Request logging of authenticated user and endpoint
- Spring Boot auto-configuration
- MockMvc integration tests

## Tech Stack

- Java 17
- Spring Boot 3.3.2
- Spring Security
- JJWT 0.12.6
- Maven multi-module build

## How to Run in IntelliJ

1. Open IntelliJ IDEA.
2. Click **Open** and select the root folder: `senior-java-spring-security-assessment`.
3. Let IntelliJ import the Maven project.
4. Make sure the project SDK is set to **Java 17**.
5. Run `SampleApplication` from the `sample-application` module.

## How to Build from Terminal

```bash
mvn clean install
```

## Run Only the Sample App

From the root project:

```bash
mvn -pl sample-application spring-boot:run
```

Or from inside `sample-application`:

```bash
mvn spring-boot:run
```

## Default Users

- `user` / `password`
- `admin` / `password`

## Postman Test Flow

### 1. Health Check

`GET http://localhost:8080/api/public/health`

Expected response:

```json
{
  "status": "UP",
  "service": "sample-application"
}
```

### 2. Login

`POST http://localhost:8080/api/auth/login`

Headers:

`Content-Type: application/json`

Body:

```json
{
  "username": "admin",
  "password": "password"
}
```

Sample response:

```json
{
  "userId": 2,
  "username": "admin",
  "roles": ["ROLE_ADMIN", "ROLE_USER"],
  "token": "<jwt>",
  "expiresInMillis": 3600000
}
```

### 3. Authenticated User Endpoint

`GET http://localhost:8080/api/user/me`

Headers:

`Authorization: Bearer <jwt>`

### 4. Admin Endpoint

`GET http://localhost:8080/api/admin/users`

Headers:

`Authorization: Bearer <jwt>`

Use the `admin` token to get a successful response.
Use the `user` token to see `403 Forbidden`.

## Design Decisions

- Cross-cutting concerns are pushed into the reusable starter.
- The consuming application defines business endpoints and access rules.
- Users are stored in-memory to keep the exercise focused on architecture and security.
- URL-level and method-level authorization are both demonstrated.

## Trade-Offs

- In-memory storage is fine for a take-home demo but should be replaced by a database in production.
- A production version would likely add refresh tokens, secret rotation, auditing, and token revocation.
