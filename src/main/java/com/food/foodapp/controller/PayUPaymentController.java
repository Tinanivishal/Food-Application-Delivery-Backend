package com.food.foodapp.controller;

import com.food.foodapp.service.PaymentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/payment")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/create-order")
    public ResponseEntity<?> createOrder(@RequestBody Map<String, Object> payload) {
        try {
            int amount = (int) payload.get("amount");
            String paymentMethod = (String) payload.getOrDefault("payment_method", "card");

            Map<String, Object> order = paymentService.createOrder(amount, paymentMethod);
            return ResponseEntity.ok(order);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of(
                            "error", "Failed to create order",
                            "message", e.getMessage()
                    ));
        }
    }

    @PostMapping("/verify")
    public ResponseEntity<?> verifyPayment(@RequestBody Map<String, String> payload) {
        try {
            boolean isValid = paymentService.verifySignature(
                    payload.get("razorpay_order_id"),
                    payload.get("razorpay_payment_id"),
                    payload.get("razorpay_signature")
            );

            if (isValid) {
                return ResponseEntity.ok(Map.of(
                        "status", "success",
                        "message", "Payment verified successfully",
                        "order_id", payload.get("razorpay_order_id"),
                        "payment_id", payload.get("razorpay_payment_id")
                ));
            } else {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(Map.of(
                        "status", "error",
                        "message", "Invalid payment signature"
                ));
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of(
                            "status", "error",
                            "message", "Verification failed: " + e.getMessage()
                    ));
        }
    }

    // Optional endpoint for manual payment capture
    @PostMapping("/capture/{paymentId}")
    public ResponseEntity<?> capturePayment(
            @PathVariable String paymentId,
            @RequestParam int amount) {
        try {
            boolean success = paymentService.capturePayment(paymentId, amount);
            return ResponseEntity.ok(Map.of(
                    "status", success ? "success" : "failed",
                    "payment_id", paymentId
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of(
                            "error", "Payment capture failed",
                            "message", e.getMessage()
                    ));
        }
    }
}