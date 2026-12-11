# CampusConnect architecture

## Traditional application
A self-contained Spring Boot MVC application serves Thymeleaf pages, applies Spring Security form login and uses Spring Data JPA with an H2 in-memory database. Tailwind CSS is used for styling.

## SPA architecture
The React/Vite frontend uses OAuth2/OIDC Authorization Code with PKCE against a Spring Authorization Server. Requests pass through Spring Cloud Gateway to a Spring Boot REST API. The API validates JWT access tokens and enforces role-based authorization. JPA persists domain data in H2.

## Services
- Authorization server: 9000
- API gateway: 8080
- Backend API: 8082
- Vite frontend: 5173
- Traditional application: 8081
