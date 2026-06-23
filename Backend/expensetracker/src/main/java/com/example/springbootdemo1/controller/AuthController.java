package com.example.springbootdemo1.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.springbootdemo1.model.User;
import com.example.springbootdemo1.service.UserService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/auth")
public class AuthController {
	@Autowired
	 private UserService userservice;
	
	@PostMapping("/register")
	 public User registerUser(@RequestBody User user) {
		System.out.println("REGISTER API HIT");
		 return userservice.registerUser(user);
	 }
	@PostMapping("/login")
	 public User loginUser(@RequestBody User user) {
		 return userservice.loginUser(user.getEmail(), user.getPassword());
	 }
	

}
