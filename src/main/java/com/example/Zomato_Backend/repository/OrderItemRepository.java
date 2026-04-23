package com.example.Zomato_Backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Zomato_Backend.models.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Integer>{

}
