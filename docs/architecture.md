# Architecture Overview

This document describes the high‑level architecture of the enterprise platform contained in this repository.  The platform adopts a **microservice architecture** built with Spring Boot 3 and Java 17.  Each service follows a consistent project structure with code under `src/main/java`, configuration under `src/main/resources` and test cases under `src/test/java`【834491515406517†L139-L149】.  Within each service the code is organised into controller, service and repository layers【834491515406517†L156-L167】 to enforce separation of concerns.

## Microservices

The system is composed of several independent microservices which communicate via RESTful APIs over HTTP.  Microservices can be deployed independently, scale separately and evolve without affecting each other【834491515406517†L156-L167】.  The key services are:

| Service | Port | Responsibilities |
|-------|------|-----------------|
| **Auth Service** | `8081` | User registration, credential storage, JWT issuance, OAuth2 and SAML integration.  Persists users in PostgreSQL and exposes endpoints for login/registration. |
| **User Service** | `8082` | Manages user onboarding and profile data.  Requires JWTs issued by the Auth Service and stores profiles in PostgreSQL. |
| **Order Service** | `8083` | Ingests orders, processes them asynchronously and tracks their status.  Demonstrates asynchronous processing using `@Async`. |
| **Telemetry Service** | `8084` | Collects telemetry events and metrics.  Provides ingestion and query APIs. |
| **Integration Gateway** | `8085` | Connects to legacy SOAP services and external REST APIs.  Abstracts away protocol differences and provides a secure façade. |
| **Voice Service** | `8086` | Implements basic IVR/voice flows via REST endpoints.  Manages call sessions and prompts. |

All services are configured to run against a shared PostgreSQL instance when orchestrated via `docker‑compose`.  Each service is packaged as a Docker container with its own `Dockerfile` and exposes an OpenAPI definition at `/v3/api-docs` and a Swagger UI at `/swagger-ui.html`.

## Front‑end Applications

Two front‑end applications provide a user interface to the platform’s data:

1. **dashboard‑react** – A React 18 application using Material UI.  It performs authentication against the auth service, stores the returned JWT in `localStorage` and calls the user, order and telemetry services to display counts and dashboards.  The React app uses [module federation](https://webpack.js.org/concepts/module-federation/) to integrate an Angular micro‑frontend.
2. **admin‑angular** – A minimal Angular 16 application compiled separately and exposed via module federation.  It demonstrates the micro‑frontend pattern where disparate frameworks can coexist on the same page.

## Data Persistence

Each service that requires persistence uses Spring Data JPA with PostgreSQL.  Entities are mapped via JPA annotations and repositories extend `JpaRepository` to leverage Spring Data’s query abstractions.  The `spring.jpa.hibernate.ddl-auto=update` property is used for automatic schema evolution in development environments.  For production deployments, schema migrations should be managed via Flyway or Liquibase.

## Communication & Security

Services communicate using synchronous REST calls.  Authentication is handled via stateless JWTs issued by the Auth Service.  The resource services (user, order, telemetry, integration and voice) are configured as OAuth2 resource servers and validate incoming JWTs using the shared secret key.  Certain administrative endpoints require the `ROLE_ADMIN` authority and are protected via Spring Security method security.

SAML integration is stubbed out in the auth service via a `RelyingPartyRegistrationRepository`.  In a real deployment this would be configured with metadata from a corporate identity provider.  The stub exists to illustrate how SAML can be integrated without complicating the rest of the codebase.

## Asynchronous Processing

The order service demonstrates asynchronous processing by creating orders and then processing them on a separate thread using `@Async`.  Orders transition through `NEW`, `PROCESSING` and `COMPLETED` states.  This pattern can be extended to implement more complex workflows such as event‑driven fulfilment pipelines.

## Legacy Integrations

The integration gateway includes stubs for calling a SOAP service and an external REST API.  Although the SOAP call is stubbed to return an echo message in this example, the structure shows how you would integrate Spring’s `WebServiceTemplate` or Apache CXF to call legacy systems.  The REST integration uses Spring’s `WebClient` to call an external user API and return the raw JSON.

## IVR / Voice Flows

The voice service demonstrates a simple IVR flow using REST endpoints.  A call session is created with a unique session identifier and returns a prompt.  Subsequent user input is handled by the service which updates the session state and returns the next prompt.  In a real environment this service would interface with a telephony provider (e.g. Twilio) and generate XML or JSON responses consumed by the IVR platform.
