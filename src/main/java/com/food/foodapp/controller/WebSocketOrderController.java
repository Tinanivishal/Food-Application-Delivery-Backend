package com.food.foodapp.controller;

import com.food.foodapp.dto.OrderNotification;
import com.food.foodapp.dto.OrderResponseDTO;
import com.food.foodapp.entity.Order;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;

@Controller
@CrossOrigin
public class WebSocketOrderController {

    private final SimpMessagingTemplate messagingTemplate;

    public WebSocketOrderController(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    @MessageMapping("/order/update")
    @SendTo("/topic/orders")
    public OrderResponseDTO sendUpdate(Order order) {
        return new OrderResponseDTO(order);
    }

    public void notifyNewOrder(OrderNotification notification) {
        messagingTemplate.convertAndSend("/topic/new-orders", notification);
    }

    public void notifyOrderUpdate(OrderResponseDTO orderUpdate) {
        messagingTemplate.convertAndSend("/topic/order-updates", orderUpdate);
    }
}