package com.enterprise.auth;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point for the Auth Service.  This service is responsible for registering users,
 * authenticating credentials and issuing JWT tokens.  It also exposes SAML assertions
 * for enterprise single sign‑on scenarios.  The application is configured via
 * {@code application.yml} and relies on PostgreSQL for persistence.
 */
@SpringBootApplication
public class AuthServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(AuthServiceApplication.class, args);
    }
}
