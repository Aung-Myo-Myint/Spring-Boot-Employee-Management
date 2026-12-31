package com.example.employee.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.employee.entities.User;
import com.example.employee.repository.UserRepository;
import com.example.employee.service.AuthService;


@Controller
public class AuthController {
	
	private final UserRepository userRepository;
	private final AuthService authService;
		
	public AuthController(UserRepository userRepository, AuthService authService) {
		this.userRepository = userRepository;
		this.authService = authService; 
	}
	
	@GetMapping("/register")
	public String showRegister(Model model) {
		
		//model.addAttribute("user", new User());
		model.addAttribute("user",new User());
		return "register";
	}
	
	
	@PostMapping("/register")
	public String addUser(@ModelAttribute("user")User user) {
		authService.register(user);
		return "login";
	}



}
