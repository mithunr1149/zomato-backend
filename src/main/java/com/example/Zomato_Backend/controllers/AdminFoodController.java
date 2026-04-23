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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.example.Zomato_Backend.models.Food;
import com.example.Zomato_Backend.models.Restaurant;
import com.example.Zomato_Backend.models.User;
import com.example.Zomato_Backend.service.CreateFoodRequest; // Your request DTO
import com.example.Zomato_Backend.service.FoodService;
import com.example.Zomato_Backend.service.RestaurantService;
import com.example.Zomato_Backend.service.UserService;

@RestController
@RequestMapping("/api/admin/food")
public class AdminFoodController {
	
	@Autowired
	private FoodService foodService;
	
	@Autowired
	private UserService userService;
	
	@Autowired
	private RestaurantService restaurantService;

	/**
	 * ✅ Create a new food item for the admin's restaurant
	 */
	@PostMapping
	public ResponseEntity<Food> createFood(
			@RequestBody CreateFoodRequest req,
			@RequestHeader("Authorization") String jwt) throws Exception {
		
		// 1. Find user from JWT
		User user = userService.findUserByJwtToken(jwt);
		
		// 2. Find the restaurant owned by this user
		// We assume an admin user owns one restaurant
		Restaurant restaurant = restaurantService.findRestaurantByUserId(user.getId());
		
		// 3. Create the food
		// The req.getCategory() will be passed from the request body
		Food food = foodService.createFood(req, req.getCategory(), restaurant);
		
		return new ResponseEntity<>(food, HttpStatus.CREATED);
	}

	/**
	 * ✅ Delete a food item
	 */
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteFood(
			@PathVariable int id,
			@RequestHeader("Authorization") String jwt) throws Exception {
		
		// 1. Authenticate the user
		User user = userService.findUserByJwtToken(jwt);

		// 2. (Optional but recommended) Security Check: 
		//    Ensure the food item belongs to the user's restaurant
		Food food = foodService.findFoodById(id);
		Restaurant restaurant = restaurantService.findRestaurantByUserId(user.getId());
		
		if (food.getRestaurant() == null || food.getRestaurant().getId() != restaurant.getId()) {
			 return new ResponseEntity<>("You do not have permission to delete this food item.", HttpStatus.FORBIDDEN);
		}

		// 3. Delete the food
		foodService.deleteFood(id);
		
		return new ResponseEntity<>("Food item deleted successfully", HttpStatus.OK);
	}

	/**
	 * ✅ Update a food item's availability status (toggle)
	 */
	@PutMapping("/status/{id}")
	public ResponseEntity<Food> updateFoodAvailability(
			@PathVariable int id,
			@RequestHeader("Authorization") String jwt) throws Exception {
		
		// 1. Authenticate the user
		User user = userService.findUserByJwtToken(jwt);

		// 2. (Optional but recommended) Security Check:
		Food food = foodService.findFoodById(id);
		Restaurant restaurant = restaurantService.findRestaurantByUserId(user.getId());

		if (food.getRestaurant() == null || food.getRestaurant().getId() != restaurant.getId()) {
			 return new ResponseEntity("You do not have permission to update this food item.", HttpStatus.FORBIDDEN);
		}

		// 3. Update the status
		Food updatedFood = foodService.updateAvailabiltyStatus(id);
		
		return new ResponseEntity<>(updatedFood, HttpStatus.OK);
	}

	/**
	 * ✅ Get all food items for the admin's restaurant
	 * This method also supports filtering, just like your FoodService
	 */
//	@GetMapping
//	public ResponseEntity<List<Food>> getRestaurantFoods(
//			@RequestHeader("Authorization") String jwt,
//			@RequestParam(required = false) boolean isveg,
//			@RequestParam(required = false) boolean isnonveg,
//			@RequestParam(required = false) boolean seasonal,
//			@RequestParam(required = false) String foodCategory) throws Exception {
//		
//		// 1. Find user from JWT
//		User user = userService.findUserByJwtToken(jwt);
//		
//		// 2. Find the restaurant owned by this user
//		Restaurant restaurant = restaurantService.findRestaurantByUserId(user.getId());
//		
//		// 3. Get all foods for that restaurant, applying filters
//		List<Food> foods = foodService.getRestaurantsFood(
//				restaurant.getId(), isveg, isnonveg, seasonal, foodCategory);
//		
//		return new ResponseEntity<>(foods, HttpStatus.OK);
//	}
}