package com.app.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin")
public class AdminController {

	@GetMapping
//	@PreAuthorize("hasRole('ROLE_ADMIN')")
	public String greet() {
		return "Hello, from <b>Admin</b>";
	}
}
