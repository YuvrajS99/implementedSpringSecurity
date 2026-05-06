# Spring Security JWT Authentication System

A simple Spring Boot backend project implementing JWT Authentication and Role-Based Authorization using Spring Security.

## Features

- User Signup API
- User Login API
- JWT Token Generation
- JWT Authentication Filter
- Role-Based Access Control (ADMIN / USER)
- BCrypt Password Encryption
- Stateless Session Management
- Protected APIs using Spring Security

## Tech Stack

- Java
- Spring Boot
- Spring Security
- JWT
- PostgreSQL
- Maven

## APIs

### Signup

POST `/auth/signup`

```json
{
  "username": "Yuvraj",
  "email": "yuva@gmail.com",
  "password": "yuva123"
}
```

---

### Login

POST `/auth/login`

```json
{
  "email": "yuva@gmail.com",
  "password": "yuva123"
}
```

Returns JWT Token.

---

### Admin API

GET `/admin/test`

Requires ADMIN role.

---

### User API

GET `/user/test`

Accessible by USER and ADMIN roles.

## Security Concepts Implemented

- Authentication
- Authorization
- JWT Token Validation
- Spring Security Filter Chain
- Custom JWT Filter
- Stateless Authentication
- Role-Based Access Control (RBAC)

## Project Structure

```text
src
 └── main
     └── java
         └── com.basicauthsystem.authsystem
             ├── config
             ├── controller
             ├── dto
             ├── entity
             ├── repository
             ├── security
             └── service
```

## Author

Yuvraj Sanap
