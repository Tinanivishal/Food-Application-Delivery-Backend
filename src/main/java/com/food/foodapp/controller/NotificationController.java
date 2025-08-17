package com.food.foodapp.controller;

import com.food.foodapp.dto.OrderNotification;
//import com.food.foodapp.service.DeliveryAgentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin
public class NotificationController {

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    @Autowired
    private WebSocketOrderController webSocketOrderController;

//    @Autowired
//    private DeliveryAgentService deliveryAgentService;

    public void notifyRestaurant(OrderNotification notification) {
        webSocketOrderController.notifyNewOrder(notification);
    }

    public void notifyAgent(String agentUsername, OrderNotification notification) {
        messagingTemplate.convertAndSendToUser(
                agentUsername,
                "/queue/agent-notifications",
                notification
        );
    }
}