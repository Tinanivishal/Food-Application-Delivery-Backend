package com.food.foodapp.dto;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeliveryAgentDto {

    private Long id;
    private String username;
    private String password;
    private String phoneNumber;
    private String status;
    private Double currentLatitude;
    private Double currentLongitude;
}