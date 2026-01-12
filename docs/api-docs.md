# API Documentation

This platform uses **OpenAPI** (formerly known as Swagger) to document all HTTP endpoints.  Each Spring Boot service includes the `springdoc-openapi-starter-webmvc-ui` dependency which automatically generates an OpenAPI 3 specification at `/v3/api-docs` and provides an interactive Swagger UI at `/swagger-ui.html`.  When running the stack locally via Docker Compose you can access these UIs on each service’s port.

Below is a high‑level summary of the major API endpoints.  For full request/response schemas consult the Swagger UI.

## Auth Service

| Endpoint | Method | Description |
|---------|-------|-------------|
| `/api/auth/register` | POST | Registers a new user.  Accepts a JSON body with `username`, `password` and `roles` and returns a JWT token. |
| `/api/auth/login` | POST | Authenticates a user.  Accepts a JSON body with `username` and `password` and returns a JWT token. |

The auth service also defines the `/v3/api-docs` and `/swagger-ui.html` endpoints which are not protected so that clients can inspect the specification without authenticating.

## User Service

| Endpoint | Method | Auth | Description |
|---------|-------|------|-------------|
| `/api/users` | POST | User | Creates a user profile.  Requires a JWT issued by the auth service. |
| `/api/users/me` | GET | User | Retrieves the profile of the currently authenticated user. |
| `/api/users/{username}` | GET | Admin | Retrieves a profile by username.  Requires `ROLE_ADMIN` authority. |

## Order Service

| Endpoint | Method | Auth | Description |
|---------|-------|------|-------------|
| `/api/orders` | POST | User | Creates a new order with a list of items.  Returns the created order and triggers asynchronous processing. |
| `/api/orders/{id}` | GET | User | Retrieves a specific order by identifier. |
| `/api/orders` | GET | Admin | Lists all orders.  Requires `ROLE_ADMIN`. |

## Telemetry Service

| Endpoint | Method | Auth | Description |
|---------|-------|------|-------------|
| `/api/metrics` | POST | User | Records a telemetry event.  Accepts `type` and `payload` query parameters. |
| `/api/metrics` | GET | Admin | Lists all telemetry events.  Requires `ROLE_ADMIN`. |

## Integration Gateway

| Endpoint | Method | Auth | Description |
|---------|-------|------|-------------|
| `/api/integration/soap/echo/{message}` | GET | Admin | Calls a legacy SOAP service.  In this example the call is stubbed and simply echoes the input. |
| `/api/integration/rest/users` | GET | Admin | Calls an external REST API to fetch a list of users. |

## Voice Service

| Endpoint | Method | Auth | Description |
|---------|-------|------|-------------|
| `/api/voice/calls` | POST | User | Starts a new IVR call session.  Accepts `callerNumber` as a query parameter and returns the session details. |
| `/api/voice/calls/{sessionId}/input` | POST | User | Handles DTMF input for an existing call session and returns the next prompt. |
| `/api/voice/calls/{sessionId}` | GET | User | Retrieves the current state of a call session. |

## Front‑end Endpoints

The front‑end applications do not expose HTTP endpoints but instead consume the APIs above.  The dashboard React application authenticates against the auth service, stores the returned JWT in `localStorage` and sets it on the `Authorization` header for subsequent requests.
