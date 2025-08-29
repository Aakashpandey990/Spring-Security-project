package com.app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.entity.User;
import com.app.service.UserService;

@RestController
@RequestMapping("/public")
public class PublicController {

	@Autowired
	UserService userService;

	@GetMapping
	public String greet() {
		return "This API is Public";
	}

	@PostMapping("/login")
	public String login(@RequestBody User user) {

		return userService.validate(user);

	}
}
