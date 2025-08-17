package com.food.foodapp.dto;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderNotification {
    private Long orderId;
    private String message;
    private Double latitude;
    private Double longitude;
}
