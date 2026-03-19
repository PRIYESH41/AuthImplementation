package com.auth.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/protect")
public class ProtectController {
	
	

	@GetMapping("/info")
	public String getInfo() {
		return "Hello People";
	}
	
	@GetMapping("/admin/info")
	public String getAdminInfo() {
		return "Admin role can access this";
	}
	
	@GetMapping("/user/info")
	public String getUserInfo() {
		return "Admin & User role can access this";
	}
}
