# Sprint Notes

## Sprint Goal

Deliver a minimum viable version of the enterprise platform with authentication, user onboarding, order processing, telemetry collection, legacy integration and IVR capabilities.  Provide a React dashboard and Angular admin module to visualise the data.

## Completed Stories

* **AUTH‑101** – Implemented the auth service with user registration, login, JWT issuance and stubbed SAML configuration.
* **USER‑102** – Built the user service with profile creation and retrieval, secured via OAuth2 resource server configuration.
* **ORD‑103** – Added order service supporting asynchronous processing and order status tracking.
* **TEL‑104** – Added telemetry service for ingesting and listing metric events.
* **INT‑105** – Implemented integration gateway with stubbed SOAP call and external REST API call.
* **IVR‑106** – Implemented voice service with basic IVR call flow and call session management.
* **FE‑107** – Developed React dashboard with Material UI and integrated Angular micro‑frontend via module federation.
* **DOC‑108** – Wrote initial architecture, API and security documentation and ADRs.

## Retrospective Highlights

* The team successfully coordinated across backend and frontend disciplines, with clear API contracts enabling parallel development.
* Integrating the Angular micro‑frontend into the React dashboard surfaced some webpack configuration challenges.  Sharing dependencies via module federation plugins required additional build tooling.
* Persisting domain data in separate schemas simplified entity modelling but required careful management of Docker Compose volumes.
* Next sprint we plan to implement centralised logging, health checks and improve integration testing across services.

## Action Items

1. Introduce Flyway migrations for database schema management.
2. Add OAuth2 refresh token support to the auth service.
3. Implement proper SOAP client using Spring Web Services for the integration gateway.
4. Add unit test coverage for the voice service controller.
5. Containerise the Angular admin module build step in CI.
