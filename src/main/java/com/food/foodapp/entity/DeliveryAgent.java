package com.food.foodapp.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "delivery_agents")
public class DeliveryAgent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;

    public DeliveryAgent() {

    }

    public Long getId() {
        return id;
    }

    public DeliveryAgent(Long id, String username, String phoneNumber, String status, String password, Double currentLatitude, Double currentLongitude, Role role) {
        this.id = id;
        this.username = username;
        this.phoneNumber = phoneNumber;
        this.status = status;
        this.password = password;
        this.currentLatitude = currentLatitude;
        this.currentLongitude = currentLongitude;
        this.role = role;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Double getCurrentLatitude() {
        return currentLatitude;
    }

    public void setCurrentLatitude(Double currentLatitude) {
        this.currentLatitude = currentLatitude;
    }

    public Double getCurrentLongitude() {
        return currentLongitude;
    }

    public void setCurrentLongitude(Double currentLongitude) {
        this.currentLongitude = currentLongitude;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    private String phoneNumber;
    private String status;
    private String password;

    private Double currentLatitude;
    private Double currentLongitude;
    @Enumerated(EnumType.STRING)
    private Role role;


}

