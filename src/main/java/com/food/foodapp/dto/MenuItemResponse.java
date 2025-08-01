package com.food.foodapp.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MenuItemResponse {
    private String name;
    private String description;
    private double price;
    private String restaurantName;
    private String restaurantImage;
}
