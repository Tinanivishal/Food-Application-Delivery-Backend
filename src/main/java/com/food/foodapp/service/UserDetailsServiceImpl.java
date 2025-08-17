package com.food.foodapp.service;

import com.food.foodapp.entity.DeliveryAgent;
import com.food.foodapp.entity.Restaurant;
import com.food.foodapp.entity.User;
import com.food.foodapp.repository.Deliveryagentrepo;
import com.food.foodapp.repository.RestaurantRepo;
import com.food.foodapp.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Collections;
import java.util.Optional;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UserRepository userRepository;
//    private final RestClient.Builder builder;

    @Autowired
    private RestaurantRepo restaurantRepo;

    @Autowired
    private Deliveryagentrepo deliveryagentrepo;

    @Autowired
    public UserDetailsServiceImpl(UserRepository userRepository, RestClient.Builder builder) {
        this.userRepository = userRepository;
//        this.builder = builder;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
//

        //admin user check
        Optional<User> user = userRepository.findByUsername(username);
        if (user.isPresent()) {
            return buildUserDetails(
                    user.get().getUsername(),
                     user.get().getPassword(),
                    "ROLE_" + user.get().getRole().name()

            );

           }
//        // restuarant user check
//        Optional<Restaurant> restaurant = restaurantRepo.findByUsername(username);
//        if (restaurant.isPresent()) {
//            return buildUserDetails(
//                    restaurant.get().getUsername(),
//                    restaurant.get().getPassword(),
//                    "ROLE_" + restaurant.get().getRole().name()
//            );
//        }
//        // delivery agent check
//
//        Optional<DeliveryAgent> agent = deliveryagentrepo.findByUsername(username);
//        if (agent.isPresent()) {
//            return buildUserDetails(
//                    agent.get().getUsername(),
//                    agent.get().getPassword(),
//                    "ROLE_" + agent.get().getRole().name()
//            );
//        }

        throw new UsernameNotFoundException("User not found with username: " + username);


    }
    private UserDetails buildUserDetails(String username, String password, String role) {
        return new org.springframework.security.core.userdetails.User(
                username,
                password,
                Collections.singletonList(new SimpleGrantedAuthority(role))
        );
    }
}
