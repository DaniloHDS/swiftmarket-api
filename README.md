# SwiftMarket API

A multi-tenant SaaS backend for grocery store logistics and **Click & Collect** (in-store pickup) management.

## Tech Stack
- **Java 17** (configured in `pom.xml`)
- **Spring Boot 3.5.13**
- **Spring Data JPA** with **MySQL**
- **Spring Security** (JWT-ready)
- **Jakarta Bean Validation**
- **Swagger / OpenAPI 3** (springdoc)
- **Lombok**, **Maven**

## Features
- [x] Multi-tenant market management
- [x] Product CRUD with market and category association
- [x] Pagination and sorting for efficient listing
- [x] Normalized relational database schema
- [ ] JWT authentication and authorization
- [ ] Click & Collect order flow

## Getting Started
1. Clone the repository.
2. Create a MySQL database and set your credentials in `application.yml`.
3. Run the app: `./mvnw spring-boot:run`
4. Open the API docs at `http://localhost:8080/swagger-ui/index.html`

## Author
Developed by [@DaniloHDS](https://github.com/DaniloHDS).
