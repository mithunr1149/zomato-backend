package com.example.Zomato_Backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Zomato_Backend.models.Cart;

public interface CartRepository extends JpaRepository<Cart, Integer>{
	public Cart findByCustomerId(int id);
}
