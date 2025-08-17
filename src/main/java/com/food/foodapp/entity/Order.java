package com.food.foodapp.entity;

import com.food.foodapp.dto.MenuItemDTO;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "orders")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;



    private LocalDateTime orderTime;

    private String status;

    private Double totalAmount;

    private Double latitude;
    private Double longitude;

    private String deliveryAddress;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "assigned_agent_id", insertable = false, updatable = false)
    private DeliveryAgent assignedAgent;

    @Column(name = "assigned_agent_id")
    private Long assignedAgentId;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", insertable = false, updatable = false)
    private User customer;

    @Column(name = "customer_id")
    private Long customerId;


    @ManyToOne
    @JoinColumn(name = "restaurant_id")
    private Restaurant restaurant;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
    private List<OrderItem> orderItems;

    @PrePersist
    public void prePersist() {
        this.orderTime = LocalDateTime.now();
        if (this.status == null) {
            this.status = "PENDING";
        }
    }

    public void setOrderItems(List<MenuItemDTO> items) {
    }
}
