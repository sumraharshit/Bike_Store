package com.store.bikestore.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GenericController {

	@GetMapping("/")
	public String getHello() {
		return "Hello World";
	}
}
