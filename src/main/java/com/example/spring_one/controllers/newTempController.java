package com.example.spring_one.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class newTempController {
	

	@GetMapping("/")
	public void printSingleMethod() {
		
	System.out.println("employee printed successfully.....");
		
	}

	
}
