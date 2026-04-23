package com.example.Zomato_Backend.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Zomato_Backend.controllers.CreateRestaurantRequest;
import com.example.Zomato_Backend.models.Address;
import com.example.Zomato_Backend.models.Restaurant;
import com.example.Zomato_Backend.models.User;
import com.example.Zomato_Backend.repository.AddressRepository;
import com.example.Zomato_Backend.repository.RestaurantRepository;
@Service
public class RestaurantServiceImplementation implements RestaurantService{
	@Autowired
	private RestaurantRepository restaurantRepository;
	@Autowired
	private AddressRepository addressRepository;
	

	@Override
	public Restaurant createRestaurant(CreateRestaurantRequest req, User user) {
	Address address=addressRepository.save(req.getAddress());
	Restaurant restaurant=new Restaurant();
	restaurant.setAddress(address);
	restaurant.setContactInformation(req.getContactInformation());
	restaurant.setCuisineType(req.getCuisineType());
	restaurant.setDescription(req.getDescription());
	restaurant.setName(req.getName());
	restaurant.setImages(req.getImages());
	restaurant.setOpeningHours(req.getOpeninghours());
	restaurant.setRegistrationDate(LocalDateTime.now());
	restaurant.setOwner(user);
	
		return restaurantRepository.save(restaurant);
	}

	@Override
	public Restaurant updateRestaurant(int restaurantId, CreateRestaurantRequest updatedRestaurant) throws Exception {
	    Restaurant restaurant = findRestaurantById(restaurantId);

	    if (updatedRestaurant.getCuisineType() != null) {
	        restaurant.setCuisineType(updatedRestaurant.getCuisineType());
	    }
	    if (updatedRestaurant.getDescription() != null) {
	        restaurant.setDescription(updatedRestaurant.getDescription());
	    }
	    if (updatedRestaurant.getName() != null) {
	        restaurant.setName(updatedRestaurant.getName());
	    }
	    if (updatedRestaurant.getOpeninghours() != null) {
	        restaurant.setOpeningHours(updatedRestaurant.getOpeninghours());
	    }

	    return restaurantRepository.save(restaurant);
	}


	@Override
	public void deleteRestaurant(int restaurantId) throws Exception {
		Restaurant restaurant=findRestaurantById(restaurantId);
		restaurantRepository.delete(restaurant);
		
	}

	@Override
	public List<Restaurant> getAllRestaurant() {
		return restaurantRepository.findAll();
	}

	@Override
	public List<Restaurant> searchRestaurant(String keyword) {
		
		return null;
	}

	@Override
	public Restaurant findRestaurantById(int restaurantId) throws Exception {
		Optional<Restaurant> opt= restaurantRepository.findById(restaurantId);
		if(opt.isEmpty()) {
			throw new Exception("Restaurant Not Found!!!!!");
		}
		return opt.get();
	}

	@Override
	public Restaurant findRestaurantByUserId(int userId) throws Exception {
		Restaurant restaurant=restaurantRepository.findByOwnerId(userId);
		if(restaurant==null) {
			throw new Exception("Restaurant Owner Not Found!!!!!");
		}
		return restaurant;
	}

	@Override
	public Restaurant updateRestaurantStatus(int id) throws Exception {
		Restaurant restaurant=findRestaurantById(id);
		restaurant.setOpen(!restaurant.isOpen());
		return restaurantRepository.save(restaurant);
	}
}
