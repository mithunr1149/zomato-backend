package com.example.Zomato_Backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Zomato_Backend.models.Restaurant;

public interface RestaurantRepository extends JpaRepository<Restaurant, Integer>{
public Restaurant findByOwnerId(int userId);
}
