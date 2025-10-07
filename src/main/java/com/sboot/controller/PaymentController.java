package com.sboot.controller;

import com.sboot.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    // Example: http://localhost:8080/api/payments/abc-123-token
    @GetMapping("/{token}")
    public String handlePayment(@PathVariable String token) {
    	 System.out.println("🔹 Payment request received for token: " + token);
    	return paymentService.processPayment(token);
    }
}
