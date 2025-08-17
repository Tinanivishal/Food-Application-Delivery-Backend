package com.food.foodapp.dto;

import com.food.foodapp.entity.MenuItem;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderRequestDTO {

    private Long restaurantId;
    private List<MenuItemDTO> items;

    private String deliveryAddress;
    private Double latitude;
    private Double longitude;
    private Double totalAmount;

}
