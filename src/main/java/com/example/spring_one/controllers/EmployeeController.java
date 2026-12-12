package com.example.spring_one.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {
	

	@GetMapping("/")
	public void printMeassage() {
		
	System.out.println("employee printed successfully.....");
		
	}

}
