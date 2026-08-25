package com.example.payment_service;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final CustomerClient customerClient;

    public PaymentController(CustomerClient customerClient) {
        this.customerClient = customerClient;
    }

    @GetMapping("/validate/{customerId}")
    public String validatePayment(
            @PathVariable String customerId) {

        CustomerResponse customer =
                customerClient.getCustomer(customerId);

        if ("ACTIVE".equals(customer.getStatus())) {
            return "Customer " + customerId +
                    " is eligible for payment";
        }

        return "Customer " + customerId +
                " is not eligible for payment";
    }
}