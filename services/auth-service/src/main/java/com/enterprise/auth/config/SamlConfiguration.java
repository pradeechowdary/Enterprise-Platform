package com.enterprise.auth.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.saml2.provider.service.registration.InMemoryRelyingPartyRegistrationRepository;
import org.springframework.security.saml2.provider.service.registration.RelyingPartyRegistration;
import org.springframework.security.saml2.provider.service.registration.RelyingPartyRegistrationRepository;

/**
 * Minimal SAML configuration stub.  In a real enterprise deployment this
 * configuration would register the service provider with an identity provider
 * (IdP) using metadata exchange.  Here we define an empty repository to allow
 * injection of the bean and demonstrate how SAML could be wired into the
 * authentication flow.  Spring Boot will ignore this repository if no
 * registrations are defined.
 */
@Configuration
public class SamlConfiguration {

    @Bean
    public RelyingPartyRegistrationRepository relyingPartyRegistrationRepository() {
        // In a real system you would load SAML metadata from a file or URL and
        // build one or more RelyingPartyRegistration instances.  Leaving this
        // repository empty indicates SAML is disabled for now.
        return new InMemoryRelyingPartyRegistrationRepository(new RelyingPartyRegistration[]{});
    }
}
