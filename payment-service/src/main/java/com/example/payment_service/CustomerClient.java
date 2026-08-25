package com.example.payment_service;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class CustomerClient {

    private final RestClient restClient;

    public CustomerClient(RestClient.Builder builder) {

        this.restClient = builder
                .baseUrl("http://localhost:8081")
                .build();
    }

    public CustomerResponse getCustomer(String customerId) {

        return restClient.get()
                .uri("/api/customers/{customerId}", customerId)
                .retrieve()
                .body(CustomerResponse.class);
    }
}