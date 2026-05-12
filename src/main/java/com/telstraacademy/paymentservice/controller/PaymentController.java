package com.telstraacademy.paymentservice.controller;

import com.telstraacademy.paymentservice.dto.PaymentResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/payments")
public class PaymentController {

    @GetMapping("/{orderId}")
    public ResponseEntity<PaymentResponse> getPaymentStatus(@PathVariable String orderId) {

        PaymentResponse response = new PaymentResponse(orderId, "SUCCESS", 1500);
        return ResponseEntity.ok(response);
    }
}
