package com.example.Zomato_Backend.service;

import java.util.List;

import com.example.Zomato_Backend.controllers.OrderRequest;
import com.example.Zomato_Backend.models.Order;
import com.example.Zomato_Backend.models.User;

public interface OrderService {
    public Order createOrder(OrderRequest order, User user);

    public Order updateOrder(Long orderId, String orderStatus) throws Exception;

    public void cancelOrder(Long orderId) throws Exception;

    public List<Order> getUsersOrder(Long userId) throws Exception;

    public List<Order> getRestaurantsOrder(Long restaurantId, String orderStatus) throws Exception;
}
