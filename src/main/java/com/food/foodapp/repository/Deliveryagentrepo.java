package com.food.foodapp.repository;

import com.food.foodapp.entity.DeliveryAgent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface Deliveryagentrepo extends JpaRepository<DeliveryAgent, Long> {
    Optional<DeliveryAgent> findByUsername(String username);
}
