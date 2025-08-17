package com.food.foodapp.controller;

import com.food.foodapp.dto.OrderRequestDTO;
import com.food.foodapp.entity.Order;
import com.food.foodapp.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/user") // Use POST for @RequestBody
    public Order securedEndpoint(
            @RequestHeader("Authorization") String authHeader,
            @RequestBody OrderRequestDTO orderRequestDTO) {

        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7);
            return orderService.createOrder(token, orderRequestDTO);
        }

        throw new RuntimeException("Invalid token");
    }
}
