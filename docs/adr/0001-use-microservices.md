# 1. Use Microservices Architecture

## Status

Accepted – 2026‑01‑11

## Context

The platform needs to support independent development, deployment and scaling of loosely coupled business capabilities such as authentication, user onboarding, order processing, telemetry collection, integration with legacy systems and IVR flows.  A monolithic architecture would couple these domains together and slow down delivery.

## Decision

We will adopt a **microservice architecture**.  Each bounded context will be implemented as its own Spring Boot application exposing a REST API and packaged as a Docker container.  The services will communicate synchronously over HTTP and share a common authentication mechanism using stateless JWTs.  A PostgreSQL database will be provisioned per service to achieve data ownership and avoid cross‑service coupling.

## Consequences

* Each service can be deployed and scaled independently.
* Service boundaries must be carefully designed to avoid chatty communication.
* Operational complexity increases due to the number of deployable units; CI/CD pipelines and infrastructure as code are required to manage the lifecycle.
* Shared authentication logic lives in the auth service; all other services must be configured as resource servers.
