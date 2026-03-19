package com.auth.demo.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/public")
public class PublicController {

	
	@GetMapping("/info")
	public String getInfo() {
		return "Hello People";
	}
	
	@GetMapping("/home")
	public String home() {
		return "Home Page";
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@GetMapping("/hadmin")
	public String protect() {
		return "Protected with Pre Authorize";
	}
}
