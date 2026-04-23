package com.example.Zomato_Backend.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.GetExchange;

import com.example.Zomato_Backend.models.Restaurant;
import com.example.Zomato_Backend.models.RestaurantDTO;
import com.example.Zomato_Backend.models.User;
import com.example.Zomato_Backend.service.RestaurantService;
import com.example.Zomato_Backend.service.UserService;

@RestController
@RequestMapping("/api/restaurants")
public class RestaurantController {

    @Autowired
    private RestaurantService restaurantService;

    @Autowired
    private UserService userService;

    // ✅ Search restaurant by keyword
    @GetMapping("/search")
    public ResponseEntity<List<Restaurant>> searchRestaurant(
            @RequestParam String keyword,
            @RequestHeader("Authorization") String jwt) throws Exception {

        // 1️⃣ Validate user via JWT (optional if public endpoint)
        userService.findUserByJwtToken(jwt);

        // 2️⃣ Search restaurants by keyword
        List<Restaurant> restaurants = restaurantService.searchRestaurant(keyword);

        // 3️⃣ Return 200 OK instead of 201 (Created)
        return new ResponseEntity<>(restaurants, HttpStatus.OK);
    }

    // ✅ Get all restaurants
    @GetMapping
    public ResponseEntity<List<Restaurant>> getAllRestaurant(
            @RequestHeader("Authorization") String jwt) throws Exception {

        // 1️⃣ Validate user
        userService.findUserByJwtToken(jwt);

        // 2️⃣ Fetch all restaurants
        List<Restaurant> restaurants = restaurantService.getAllRestaurant();

        // 3️⃣ Return 200 OK
        return new ResponseEntity<>(restaurants, HttpStatus.OK);
    }

    // ✅ Get restaurant by ID
    @GetMapping("/{id}")
    public ResponseEntity<Restaurant> findRestaurantById(
            @PathVariable int id,
            @RequestHeader("Authorization") String jwt) throws Exception {

        // 1️⃣ Validate user
        userService.findUserByJwtToken(jwt);

        // 2️⃣ Fetch restaurant
        Restaurant restaurant = restaurantService.findRestaurantById(id);

        // 3️⃣ Return 200 OK
        return new ResponseEntity<>(restaurant, HttpStatus.OK);
    }
}
