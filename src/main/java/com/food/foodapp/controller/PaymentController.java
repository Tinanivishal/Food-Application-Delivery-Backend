package com.food.foodapp.controller;

import com.food.foodapp.entity.Order;
import com.food.foodapp.service.OrderService;
import lombok.Value;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/payment")
public class PaymentController {
//
//    @Value("${razorpay.key.id}")
//    private String razorpayKeyId;
//
//    @Value("${razorpay.key.secret}")
//    private String razorpayKeySecret;
//
//    @Autowired
//    private OrderService orderService;
//
//    @PostMapping("/create-order")
//    public ResponseEntity<Map<String, String>> createOrder(@RequestBody PaymentOrderRequest request) {
//        try {
//            RazorpayClient razorpay = new RazorpayClient(razorpayKeyId, razorpayKeySecret);
//
//            JSONObject orderRequest = new JSONObject();
//            orderRequest.put("amount", request.getAmount()); // amount in paise
//            orderRequest.put("currency", request.getCurrency());
//            orderRequest.put("receipt", request.getReceipt());
//            orderRequest.put("payment_capture", 1); // auto capture
//
//            Order order = razorpay.orders.create(orderRequest);
//
//            Map<String, String> response = new HashMap<>();
//            response.put("orderId", order.get("id"));
//            response.put("currency", order.get("currency"));
//            response.put("amount", order.get("amount").toString());
//            response.put("key", razorpayKeyId);
//
//            return ResponseEntity.ok(response);
//        } catch (Exception e) {
//            e.printStackTrace();
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
//        }
//    }
//
//    @PostMapping("/verify")
//    public ResponseEntity<PaymentVerificationResponse> verifyPayment(
//            @RequestBody PaymentVerificationRequest request) {
//
//        try {
//            String generatedSignature = HmacSHA256(request.getRazorpayOrderId() + "|" +
//                    request.getRazorpayPaymentId(), razorpayKeySecret);
//
//            if (generatedSignature.equals(request.getRazorpaySignature())) {
//                // Signature is valid, save order to database
//                OrderDto orderDto = orderService.createOrder(
//                        request.getRazorpayOrderId(),
//                        request.getRazorpayPaymentId(),
//                        request.getOrderData());
//
//                return ResponseEntity.ok(new PaymentVerificationResponse(
//                        true,
//                        "Payment verified successfully",
//                        orderDto.getId()));
//            } else {
//                return ResponseEntity.ok(new PaymentVerificationResponse(
//                        false,
//                        "Payment verification failed",
//                        null));
//            }
//        } catch (Exception e) {
//            e.printStackTrace();
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
//        }
//    }
//
//    private String HmacSHA256(String data, String secret) throws Exception {
//        Mac sha256_HMAC = Mac.getInstance("HmacSHA256");
//        SecretKeySpec secret_key = new SecretKeySpec(secret.getBytes(), "HmacSHA256");
//        sha256_HMAC.init(secret_key);
//
//        byte[] hash = sha256_HMAC.doFinal(data.getBytes());
//        return bytesToHex(hash);
//    }
//
//    private String bytesToHex(byte[] bytes) {
//        StringBuilder result = new StringBuilder();
//        for (byte b : bytes) {
//            result.append(String.format("%02x", b));
//        }
//        return result.toString();
//    }
}
