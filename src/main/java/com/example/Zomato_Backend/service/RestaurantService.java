package com.example.Zomato_Backend.service;

import java.util.List;

import com.example.Zomato_Backend.controllers.CreateRestaurantRequest;
import com.example.Zomato_Backend.models.Restaurant;
import com.example.Zomato_Backend.models.User;

public interface RestaurantService {
	public Restaurant createRestaurant(CreateRestaurantRequest req, User user);
	public Restaurant updateRestaurant(int restaurantId,CreateRestaurantRequest updatedRestaurant) throws Exception;
	public void deleteRestaurant(int restaurantId)throws Exception;
	public List<Restaurant> getAllRestaurant();
	public List<Restaurant> searchRestaurant(String keyword);
	public Restaurant findRestaurantById(int restaurantId) throws Exception;
	public Restaurant findRestaurantByUserId(int userId) throws Exception;
	public Restaurant updateRestaurantStatus(int id) throws Exception;
}
