package com.food.foodapp.dto;

import com.food.foodapp.entity.Role;
import lombok.Data;

@Data
public class AuthRequest {
    private String username;
    private String password;
    private Role role;



}
