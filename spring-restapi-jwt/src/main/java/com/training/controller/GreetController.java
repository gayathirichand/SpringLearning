package com.training.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetController {

	@GetMapping("/greet/{username}")
	public ResponseEntity<String> greet(@PathVariable String username) {
		return ResponseEntity.ok(username+" Have a great day");
	}
	
	@GetMapping("/show")
	public String show() {
		return "user can access this";
	}
}