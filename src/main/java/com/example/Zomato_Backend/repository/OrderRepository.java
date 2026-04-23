package com.example.Zomato_Backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Zomato_Backend.models.Order;

public interface OrderRepository extends JpaRepository<Order, Integer>{
	public List<Order> findByCustomerId(int userId);
	public List<Order> findByRestaurantId(int restaurantId);
}
