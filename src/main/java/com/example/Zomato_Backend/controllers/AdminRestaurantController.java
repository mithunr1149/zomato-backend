package com.example.Zomato_Backend.controllers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.Zomato_Backend.models.Restaurant;
import com.example.Zomato_Backend.models.User;
import com.example.Zomato_Backend.service.RestaurantService;
import com.example.Zomato_Backend.service.UserService;
@RestController
@RequestMapping("/api/admin/restaurants")
public class AdminRestaurantController {

    @Autowired
    private RestaurantService restaurantService;

    @Autowired
    private UserService userService;

    // ✅ Create a restaurant
    @PostMapping("/create")
    public ResponseEntity<Restaurant> createRestaurant(
            @RequestBody CreateRestaurantRequest req,
            @RequestHeader("Authorization") String jwt) throws Exception {

        // 1️⃣ Get user from JWT
        User user = userService.findUserByJwtToken(jwt);

        // 2️⃣ Create restaurant for that user
        Restaurant restaurant = restaurantService.createRestaurant(req, user);

        // 3️⃣ Return the created restaurant
        return new ResponseEntity<>(restaurant, HttpStatus.CREATED);
    }

    // ✅ Update restaurant details
    @PutMapping("/{id}")
    public ResponseEntity<Restaurant> updateRestaurant(
            @PathVariable int id,
            @RequestBody CreateRestaurantRequest req,
            @RequestHeader("Authorization") String jwt) throws Exception {

        // Optional: verify if user is admin/owner using userService
        userService.findUserByJwtToken(jwt);

        Restaurant updated = restaurantService.updateRestaurant(id, req);
        return new ResponseEntity<>(updated, HttpStatus.OK);
    }

    // ✅ Delete a restaurant
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteRestaurant(
            @PathVariable int id,
            @RequestHeader("Authorization") String jwt) throws Exception {

        userService.findUserByJwtToken(jwt);
        restaurantService.deleteRestaurant(id);

        return new ResponseEntity<>("Restaurant deleted successfully", HttpStatus.OK);
    }

    // ✅ Get all restaurants (admin)
    @GetMapping
    public ResponseEntity<List<Restaurant>> getAllRestaurants(
            @RequestHeader("Authorization") String jwt) throws Exception {

        userService.findUserByJwtToken(jwt);
        List<Restaurant> restaurants = restaurantService.getAllRestaurant();

        return new ResponseEntity<>(restaurants, HttpStatus.OK);
    }

    // ✅ Get restaurant by user ID
    @GetMapping("/owner")
    public ResponseEntity<Restaurant> getRestaurantByUser(
            @RequestHeader("Authorization") String jwt) throws Exception {

        User user = userService.findUserByJwtToken(jwt);
        Restaurant restaurant = restaurantService.findRestaurantByUserId(user.getId());

        return new ResponseEntity<>(restaurant, HttpStatus.OK);
    }

    // ✅ Toggle restaurant open/close status
    @PutMapping("/status/{id}")
    public ResponseEntity<Restaurant> updateRestaurantStatus(
            @PathVariable int id,
            @RequestHeader("Authorization") String jwt) throws Exception {

        userService.findUserByJwtToken(jwt);
        Restaurant restaurant = restaurantService.updateRestaurantStatus(id);

        return new ResponseEntity<>(restaurant, HttpStatus.OK);
    }
}