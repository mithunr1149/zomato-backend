package com.example.Zomato_Backend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Zomato_Backend.config.JwtUtil;
import com.example.Zomato_Backend.models.User;
import com.example.Zomato_Backend.repository.UserRepository;



	@Service
	public class UserServiceImplementation implements UserService {

	    @Autowired
	    private JwtUtil jwtUtil;

	    @Autowired
	    private UserRepository userRepository;

	    @Override
	    public User findUserByJwtToken(String jwt) throws Exception {
	        // Remove "Bearer " prefix if present
	        String token = jwt.startsWith("Bearer ") ? jwt.substring(7) : jwt;

	        // Extract username (email) from JWT
	        String email = jwtUtil.extractUsername(token);

	        // Fetch user from DB
	        User user = userRepository.findByEmail(email);
	        if (user == null) {
	            throw new Exception("User not found for email: " + email);
	        }
	        return user;
	    }

	    @Override
	    public User findUserByEmail(String email) throws Exception {
	        User user = userRepository.findByEmail(email);
	        if (user == null) {
	            throw new Exception("User not found for email: " + email);
	        }
	        return user;
	    }
}
