package com.example.Zomato_Backend.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.Zomato_Backend.models.Food;
import com.example.Zomato_Backend.models.Restaurant;
import com.example.Zomato_Backend.models.User;
import com.example.Zomato_Backend.service.CreateFoodRequest;
import com.example.Zomato_Backend.service.FoodService;
import com.example.Zomato_Backend.service.RestaurantService;
import com.example.Zomato_Backend.service.UserService;

@RestController
@RequestMapping("api/food")
public class FoodController {


	@Autowired
	private FoodService foodService;
	
	@Autowired
	private UserService userService;
	
	@Autowired
	private RestaurantService restaurantService;

	@GetMapping("/search")
	public ResponseEntity <List<Food>> searchFood(
			@RequestParam String name,
			@RequestHeader("Authorization") String jwt) throws Exception {
		// 1. Find user from JWT
		User user = userService.findUserByJwtToken(jwt);
		// 3. Create the food
		// The req.getCategory() will be passed from the request body
		List<Food> foods = foodService.searchFood(name);
		return new ResponseEntity<>(foods, HttpStatus.CREATED);
	}
	
	@GetMapping("/restaurant")
	public ResponseEntity<List<Food>> getRestaurantFoods(
			@RequestHeader("Authorization") String jwt,
			@RequestParam(required = false) boolean isveg,
			@RequestParam(required = false) boolean isnonveg,
			@RequestParam(required = false) boolean seasonal,
			@RequestParam(required = false) String foodCategory) throws Exception {
		
		// 1. Find user from JWT
		User user = userService.findUserByJwtToken(jwt);
		
		// 2. Find the restaurant owned by this user
		Restaurant restaurant = restaurantService.findRestaurantByUserId(user.getId());
		
		// 3. Get all foods for that restaurant, applying filters
		List<Food> foods = foodService.getRestaurantsFood(
				restaurant.getId(), isveg, isnonveg, seasonal, foodCategory);
		
		return new ResponseEntity<>(foods, HttpStatus.OK);
	}
}
