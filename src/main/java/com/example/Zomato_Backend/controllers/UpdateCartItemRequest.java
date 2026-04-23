package com.example.Zomato_Backend.controllers;

import lombok.Data;

@Data
public class UpdateCartItemRequest {
	private int cartItemId;
	private int quantity;

}
