package com.example.Zomato_Backend.controllers;

import com.example.Zomato_Backend.models.Address;

import lombok.Data;
@Data
public class OrderRequest {
	private int restaurantId;
	private Address deliveryAddress;
}
