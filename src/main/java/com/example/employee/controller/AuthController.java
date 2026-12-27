package com.example.employee.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AuthController {

	
	@GetMapping("employees/register")
	public String showRegister() {
		return "register";
	}


	@GetMapping("employees/login")
	public String showLogin(){
		return "login";

	}
}
