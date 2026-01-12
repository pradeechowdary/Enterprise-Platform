# Enterprise Platform Monorepo

This repository represents a realistic **enterprise-scale** platform modeled on an Amazon‑style internal order and fulfilment system.  The code is organised using a monorepo layout so that multiple microservices and front‑end applications can be developed, tested and deployed together.  Each service follows the standard Spring Boot project structure where application logic lives under `src/main/java`, configuration and static resources live under `src/main/resources`, and tests live under `src/test/java`【834491515406517†L139-L149】.  Within each service, the code is organised into **controller**, **service** and **repository** layers【834491515406517†L156-L167】.

## Contents

* **services/** – Spring Boot microservices with REST APIs, persistence and security
* **frontends/** – React and Angular front‑end applications using Material UI and micro‑frontend patterns
* **utilities/** – a C++ utility for configuration parsing and system‑level tasks
* **ci-cd/** – CI/CD pipeline definitions for automated builds, tests and container packaging
* **docker-compose.yml** – compose file to orchestrate the services and a shared PostgreSQL database
* **docs/** – architecture overview, API documentation, security notes, ADRs and sprint notes

## Architecture Overview

The system comprises several independent microservices communicating over RESTful APIs.  Each microservice can be deployed independently, scaled horizontally and upgraded without affecting the others【834491515406517†L156-L167】.  The services use Spring Boot 3 on Java 17 with PostgreSQL for persistence.  The **Auth Service** exposes OAuth2, JWT and SAML‑based authentication, while other services delegate authentication to it via stateless JWTs.  A **User Service** manages onboarding and profile data.  An **Order Service** handles order ingestion, processing and fulfilment.  A **Telemetry Service** collects metrics and telemetry events.  An **Integration Gateway** connects the system to external SOAP and .NET REST APIs.  A **Voice Service** powers IVR/voice flows through secure REST endpoints.

Front‑end applications are located under `frontends/`.  The **dashboard-react** module implements an internal dashboard using React and Material UI.  The **admin-angular** module demonstrates a micro‑frontend served via Angular and Webpack module federation, allowing React and Angular components to coexist on the same page.

For more details on the architecture, see **docs/architecture.md**.  For security details, see **docs/security.md**.  API definitions are documented using OpenAPI and served via each service at `/swagger-ui.html`.
