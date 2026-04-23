package com.example.Zomato_Backend.controllers;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/admin")
@RestController
public class ProtectedRoutes {
	@GetMapping("/protected")
	public String protectedRoute(Authentication authentication) {
	    System.out.println("Principal: " + authentication.getPrincipal());
	    System.out.println("Authorities: " + authentication.getAuthorities());
	    return "Admin Protected route is accessible";
	}
}
