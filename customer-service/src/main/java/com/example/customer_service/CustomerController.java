package com.example.customer_service;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    @GetMapping("/{customerId}")
    public Customer getCustomer(@PathVariable String customerId) {

        if (customerId.equals("C101")) {
            return new Customer(
                    "C101",
                    "Rahul",
                    "ACTIVE"
            );
        }

        return new Customer(
                customerId,
                "Unknown Customer",
                "INACTIVE"
        );
    }
}