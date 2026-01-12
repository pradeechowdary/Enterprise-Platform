package com.enterprise.integration.service;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

/**
 * Service encapsulating calls to legacy SOAP services and external REST APIs.
 * In an enterprise integration gateway this service would translate between
 * internal domain objects and remote protocols.  Here we stub the SOAP call
 * and demonstrate a simple REST integration using Spring's WebClient.
 */
@Service
public class IntegrationService {
    private final WebClient webClient;

    public IntegrationService(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.build();
    }

    /**
     * Simulated SOAP echo call.  In a real implementation this method would
     * marshal the request to XML and invoke a remote SOAP endpoint using
     * WebServiceTemplate.  The response would then be unmarshalled into a
     * domain object.
     *
     * @param message input text
     * @return response from the SOAP service
     */
    public String callSoapEcho(String message) {
        // Stubbed response.  Replace with WebServiceTemplate invocation.
        return "Echo: " + message;
    }

    /**
     * Call an external REST API to retrieve a list of users.  Uses WebClient to
     * perform a non‑blocking HTTP GET.  In a real integration this method
     * would include error handling, authentication and object mapping.
     *
     * @return JSON response from the external service
     */
    public String callExternalUsersApi() {
        return webClient.get()
                .uri("https://jsonplaceholder.typicode.com/users")
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }
}
