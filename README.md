# fs-devshanthv2 — CampusConnect

CampusConnect is a university event and club management system delivered in two architectures.

- Traditional: Spring Boot MVC, Spring Security form login, Thymeleaf, Tailwind CSS, Spring Data JPA and H2.
- SPA: React + Tailwind, Spring Boot REST API, Spring Authorization Server, Spring Cloud Gateway, OAuth2/OIDC Authorization Code + PKCE, JWT resource server and H2.

## Requirements
Java 17+, Maven 3.9+ and Node.js 20+.

## Demo accounts
`admin / Admin123!` (ADMIN), `organizer / Organizer123!` (ORGANIZER), `student / Student123!` (STUDENT). Development-only credentials; change before deployment.

## Run traditional
`cd project/traditional/campus-connect && mvn spring-boot:run` — http://localhost:8081

## Run SPA (four terminals)
1. `cd project/spa/authorization-server && mvn spring-boot:run` — port 9000
2. `cd project/spa/campus-connect-backend && mvn spring-boot:run` — port 8082
3. `cd project/spa/campus-connect-api-gateway && mvn spring-boot:run` — port 8080
4. `cd project/spa/campus-connect-frontend && npm install && npm run dev` — port 5173

This is a coursework starter. Build, run and test locally before submission; demo identity data and signing keys are in-memory.
