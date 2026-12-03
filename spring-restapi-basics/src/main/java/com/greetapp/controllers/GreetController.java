package com.greetapp.controllers;

import java.util.Arrays;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetController {

	// add rest end points or rest api

	// http://localhost:8080/show
	@GetMapping("/show")
	String showMessage() {
		return "Have a great day";
	}

	// http://localhost:8080/greet/Priya- data comes in the url
	@GetMapping("/greet/{username}")
	String greetUser(@PathVariable String username) {
		return "Welcome " + username;
	}

	@GetMapping("/show-books")
	List<String> showBooks() {
		return Arrays.asList("Java", "Angular");
	}

	
	//http://localhost:8080/print?username=Priya&city=Banglore--query String
	// to retrieve query string use @RequestParam annotation
	@GetMapping("/print")
	String printDetails(@RequestParam("username") String name, @RequestParam String city) {
		return "Hello " + name+" !!!Welcome to "+city;
	}
}
