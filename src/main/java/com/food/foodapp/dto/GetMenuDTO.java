package com.food.foodapp.dto;

import com.food.foodapp.entity.Category;
import lombok.Data;

@Data
public class GetMenuDTO {
    private String name;
    private Category category;
    private Long restaurantId;
    private String restaurantImageUrl;


    public GetMenuDTO(String name, Category category, Long restaurantId, String restaurantImageUrl) {
        this.name = name;
        this.category = category;
        this.restaurantId = restaurantId;
        this.restaurantImageUrl = restaurantImageUrl;
    }


}
