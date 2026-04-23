package com.example.Zomato_Backend.service;

import com.example.Zomato_Backend.models.User;

public interface UserService {
    public User findUserByJwtToken(String jwt) throws Exception;
    public User findUserByEmail(String email) throws Exception;
}
