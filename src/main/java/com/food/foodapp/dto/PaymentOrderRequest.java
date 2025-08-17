package com.food.foodapp.dto;

import lombok.Data;

@Data
public class PaymentOrderRequest {
    private Integer amount;
    private String currency;
    private String receipt;
}