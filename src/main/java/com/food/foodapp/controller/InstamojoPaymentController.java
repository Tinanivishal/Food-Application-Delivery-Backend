package com.food.foodapp.controller;

import com.food.foodapp.service.InstamojoPaymentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/payment")
public class InstamojoPaymentController {

    private final InstamojoPaymentService instamojoPaymentService;

    public InstamojoPaymentController(InstamojoPaymentService instamojoPaymentService) {
        this.instamojoPaymentService = instamojoPaymentService;
    }

    @PostMapping("/create-instamojo-order")
    public ResponseEntity<?> createInstamojoOrder(@RequestBody Map<String, Object> payload) {
        try {
            int amount = (int) payload.get("amount");
            String buyerName = (String) payload.getOrDefault("firstname", "Test User");
            String email = (String) payload.getOrDefault("email", "test@example.com");
            String phone = (String) payload.getOrDefault("phone", "9876543210");

            String paymentUrl = instamojoPaymentService.createPaymentRequest(amount, buyerName, email, phone);

            return ResponseEntity.ok(Map.of("paymentUrl", paymentUrl));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(Map.of(
                    "error", "Failed to create Instamojo payment",
                    "message", e.getMessage()
            ));
        }
    }

    @GetMapping("/success")
    public String paymentSuccess() {
        return "Payment successful! Thank you.";
    }

    @GetMapping("/failure")
    public String paymentFailure() {
        return "Payment failed or cancelled.";
    }
}
