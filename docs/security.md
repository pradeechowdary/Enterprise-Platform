# Security Overview

The platform follows a **stateless security model** where clients authenticate once and receive a JSON Web Token (JWT) that must be presented on every subsequent request.  All services except the auth service are configured as OAuth2 **resource servers** and validate JWTs using a shared secret key.  The auth service acts as the **authorization server**, issuing tokens on successful login or registration.

## Authentication Flow

1. A client posts credentials to `/api/auth/login` or `/api/auth/register` on the auth service.
2. Upon successful authentication the auth service signs a JWT using an HMAC‑SHA512 secret and returns it to the client.  The token contains the username and a comma‑separated list of roles in its claims.
3. The client stores the token (e.g. in `localStorage`) and includes it in the `Authorization: Bearer <token>` header on subsequent requests.
4. Resource services validate incoming tokens using the same shared secret.  On successful validation Spring Security populates the `Authentication` object and makes the principal’s authorities available for method security.

## Role Based Access Control

The platform defines two roles: **ROLE_USER** and **ROLE_ADMIN**.  The default role for newly registered users is `ROLE_USER`.  Administrative endpoints such as listing all users, orders and metrics or calling integration endpoints require `ROLE_ADMIN`.  Method‑level security is enforced via `@PreAuthorize` annotations in the controllers.

## OAuth2 and JWT Resource Servers

Each microservice (except the auth service) includes the `spring-boot-starter-oauth2-resource-server` dependency.  In `application.yml` the services specify `spring.security.oauth2.resourceserver.jwt.secret` to the same Base64‑encoded secret that the auth service uses.  This causes Spring Security to automatically parse and validate the incoming JWT and populate the security context.  The user and order services additionally configure method security via `@EnableMethodSecurity` to restrict certain endpoints to administrators.

## SAML2 Integration

While OAuth2/JWT covers API‑level security, many enterprises rely on SAML 2.0 for single sign‑on.  The auth service contains a stub `SamlConfiguration` which wires an empty `RelyingPartyRegistrationRepository`.  This is a placeholder to illustrate where enterprise SAML configuration would live.  To enable SAML in a real deployment you would:

* Import metadata from the corporate IdP and build a `RelyingPartyRegistration` specifying entity IDs, assertion consumer service endpoints and credentials.
* Configure a `Saml2WebSecurityConfigurerAdapter` or equivalent in Spring Security to handle SAML authentication requests and responses.
* Exchange SAML assertions for JWTs that can be used to call resource services.

## Transport Security

For simplicity this example uses plain HTTP in `docker-compose.yml`.  In a production environment all services should be accessed over **HTTPS**.  Reverse proxies (e.g. AWS ALB, Nginx, Apache) should terminate TLS and forward requests to the containers.  Database connections should use TLS and credentials should be stored securely in a secrets manager.

## Additional Considerations

* **Password Storage** – The auth service hashes passwords using BCrypt via Spring Security’s `PasswordEncoder`.  Plaintext passwords are never stored.
* **Token Expiration** – Tokens expire after one hour (`jwt.expiration-ms=3600000`).  Clients should refresh tokens before expiry or re‑authenticate.
* **CSRF Protection** – The services disable CSRF protection because they are stateless APIs.  If a browser‑based client makes authenticated POST requests you may need to enable CSRF tokens.
