package com.example.Zomato_Backend.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.Zomato_Backend.config.CustomUserDetailsService;
import  com.example.Zomato_Backend.config.JwtUtil;
import com.example.Zomato_Backend.models.User;
import com.example.Zomato_Backend.repository.CartRepository;
import com.example.Zomato_Backend.repository.UserRepository;

@RestController
@RequestMapping("/auth")
public class AuthController {

	
	   private final AuthenticationManager authenticationManager;
	    private final JwtUtil jwtUtil;
	    private final UserRepository userRepository;
	    private final PasswordEncoder passwordEncoder;
	    private CustomUserDetailsService customUserDetailsService;
	    private CartRepository cartRepository;
	    
	    public AuthController(AuthenticationManager authenticationManager,
                JwtUtil jwtUtil,
                UserRepository userRepository,
                PasswordEncoder passwordEncoder,
                CustomUserDetailsService customUserDetailsService,
                CartRepository cartRepository) {
this.authenticationManager = authenticationManager;
this.jwtUtil = jwtUtil;
this.userRepository = userRepository;
this.passwordEncoder = passwordEncoder;
this.customUserDetailsService = customUserDetailsService;
this.cartRepository = cartRepository;
}
	    
	    @PostMapping("/login")
	    public ResponseEntity<?> login(@RequestBody AuthRequest request) {
	        try {
	            // 1. Authenticate user
	            Authentication authentication = authenticationManager.authenticate(
	                    new UsernamePasswordAuthenticationToken(
	                            request.getEmail(),   // email from request
	                            request.getPassword() // raw password from request
	                    )
	            );

	            // 2. Extract user details
	            UserDetails userDetails = (UserDetails) authentication.getPrincipal();

	            // 3. Get role (first authority)
	            String role = userDetails.getAuthorities().iterator().next().getAuthority();

	            // 4. Generate JWT
	            String token = jwtUtil.generateToken(userDetails.getUsername(), role);

	            // 5. Return response
	            return ResponseEntity.ok(new AuthResponse(token));

	        } catch (BadCredentialsException e) {
	            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
	        }
	    }


	    @GetMapping("/ping")
	    public String ping() {
	        return "pong";
	    }
	    
	    @GetMapping("/protected")
	    public String ProtectedRoute() {
	    	return "Protected route is accessible";
	    }

	    @PostMapping("/register")
	    public String register(@RequestBody User user)
	    {
	    	if(userRepository.findByEmail(user.getEmail())!=null) {
	    		return "User already exists";
	    	}
	    	user.setPassword(passwordEncoder.encode(user.getPassword()));
	    	userRepository.save(user);
			return "User registered successfully";
	    	
	    }
}
