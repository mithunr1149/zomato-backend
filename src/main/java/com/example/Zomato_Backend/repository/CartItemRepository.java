package com.example.Zomato_Backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Zomato_Backend.models.Cart;
import com.example.Zomato_Backend.models.CartItem;

public interface CartItemRepository extends JpaRepository<CartItem, Integer>{
	public Cart findUserById(int userId);

}
