package com.food.foodapp.dto;

import com.food.foodapp.entity.Order;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderResponseDTO {
    private Long orderId;
    private Long customerId;
    private Long restaurantId;
    private List<MenuItemDTO> items;

    private String deliveryAddress;
    private Double latitude;
    private Double longitude;
    private Double totalAmount;

    private String status;
    private LocalDateTime orderTime;

    public OrderResponseDTO(Order order) {

    }
}
