package com.example.Zomato_Backend.service;

import com.example.Zomato_Backend.controllers.AddCartItemRequest;
import com.example.Zomato_Backend.models.Cart;
import com.example.Zomato_Backend.models.CartItem;

public interface CartService {

	public CartItem addItemToCart(AddCartItemRequest req, String jwt) throws Exception;

	public CartItem updateCartItemQuantity(int cartItemId, int quantity) throws Exception;

	public Cart removeItemFromCart(int cartItemId, String jwt) throws Exception;

	public Long calculateCartTotals(Cart cart) throws Exception;

	public Cart findCartById(int id) throws Exception;

	public Cart findCartByUserId(int userId) throws Exception;

	public Cart clearCart(int userId) throws Exception;

}
