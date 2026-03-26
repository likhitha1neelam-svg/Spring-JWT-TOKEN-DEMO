
package com.example.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductController {

	// 🔐 This API requires JWT token
	@GetMapping("/products")
	public String getProducts() {
		return " Products fetched successfully (SECURED API) ";
	}
	
	@GetMapping("/products/admin")
	public String adminOnly() {
		return " Products fetched successfully (SECURED API) by ADMIN";
	}
	
	@GetMapping("/user")
	public String userOnly() {
	    return "Only user can access";
	}
}


