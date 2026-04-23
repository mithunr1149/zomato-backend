package com.example.Zomato_Backend.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Zomato_Backend.controllers.OrderRequest;
import com.example.Zomato_Backend.models.Order;
import com.example.Zomato_Backend.models.User;
import com.example.Zomato_Backend.repository.AddressRepository;
import com.example.Zomato_Backend.repository.OrderItemRepository;
import com.example.Zomato_Backend.repository.OrderRepository;
@Service
public class OrderServiceImplementation implements OrderService{
	@Autowired
	private OrderItemRepository orderItemRepository;
	@Autowired
	private OrderRepository orderRepository;
	@Autowired
	private AddressRepository addressRepository;
	@Autowired
	private RestaurantService restaurantService;
	@Autowired
	private CartService cartService;

	@Override
	public Order createOrder(OrderRequest order, User user) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public Order updateOrder(Long orderId, String orderStatus) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void cancelOrder(Long orderId) throws Exception {
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<Order> getUsersOrder(Long userId) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Order> getRestaurantsOrder(Long restaurantId, String orderStatus) throws Exception {
		// TODO Auto-generated method stub
		return null;
	}

}
