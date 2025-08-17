package com.food.foodapp.service;


import com.food.foodapp.controller.NotificationController;
import com.food.foodapp.controller.WebSocketOrderController;
import com.food.foodapp.dto.OrderNotification;
import com.food.foodapp.dto.OrderRequestDTO;
import com.food.foodapp.dto.OrderResponseDTO;
import com.food.foodapp.entity.DeliveryAgent;
import com.food.foodapp.entity.Order;
import com.food.foodapp.entity.Restaurant;
import com.food.foodapp.entity.User;
import com.food.foodapp.repository.Deliveryagentrepo;
import com.food.foodapp.repository.OrderRepository;
import com.food.foodapp.repository.RestaurantRepo;
import com.food.foodapp.repository.UserRepository;
import com.food.foodapp.security.JWTService;
import org.hibernate.mapping.Any;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class OrderService {
    @Autowired
    private JWTService jwtService;

    @Autowired
    private UserRepository userRepository;

    private double calculateDistance(double lat1, double lon1, double lat2, double lon2) {
        final int EARTH_RADIUS = 6371; // in km
        double dLat = Math.toRadians(lat2 - lat1);
        double dLon = Math.toRadians(lon2 - lon1);
        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2) +
                Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2)) *
                        Math.sin(dLon / 2) * Math.sin(dLon / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return EARTH_RADIUS * c;
    }

    @Autowired
    private Deliveryagentrepo deliveryagentrepo;
    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private WebSocketOrderController webSocketOrderController;

    @Autowired
    private RestaurantRepo restaurantRepo;
    @Autowired
    private NotificationController notificationController;

    public Order createOrder(String token, OrderRequestDTO orderRequestDTO) {
        try {
            String username = jwtService.extractUsername(token);
            Optional<User> userOptional = userRepository.findByUsername(username);
            Restaurant restaurant = restaurantRepo.findById(orderRequestDTO.getRestaurantId()).get();
            if (userOptional.isPresent()) {
                User user = userOptional.get();

                Order order = new Order();
                order.setCustomerId(user.getId());
                order.setOrderItems(orderRequestDTO.getItems());
                order.setLatitude(orderRequestDTO.getLatitude());
                order.setLongitude(orderRequestDTO.getLongitude());
                order.setDeliveryAddress(orderRequestDTO.getDeliveryAddress());
                order.setTotalAmount(orderRequestDTO.getTotalAmount());

                Order savedOrder= orderRepository.save(order);

                OrderNotification notification = new OrderNotification(
                        savedOrder.getId(),
                        "New order #" + savedOrder.getId(),
                        savedOrder.getLatitude(),
                        savedOrder.getLongitude()
                );
                webSocketOrderController.notifyNewOrder(notification);
                List<DeliveryAgent> deliveryAgents = deliveryagentrepo.findAll();
                for(DeliveryAgent deliveryAgent : deliveryAgents) {
                    double calculateDistance = calculateDistance(
                            restaurant.getCurrentLatitude(),
                            restaurant.getCurrentLongitude(),
                            deliveryAgent.getCurrentLatitude(),
                            deliveryAgent.getCurrentLongitude()
                    );
                    if(calculateDistance<=1.0){
                        notificationController.notifyAgent(deliveryAgent.getUsername(),notification);
                    }
                }





                notificationController.notifyRestaurant(notification);
                return savedOrder;
            } else {
                throw new RuntimeException("User not found");
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to create order: " + e.getMessage());
        }
    }
}