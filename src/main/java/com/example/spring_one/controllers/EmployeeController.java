package com.example.spring_one.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmployeeController {
	

	@GetMapping("/")
	public void printMeassage() {
		
	System.out.println("employee printed successfully.....");
		
	}

	@GetMapping("/")
	public void printMeassage2() {
		
	System.out.println("employee printed successfully for the second time .....");
		
	}

	@GetMapping("/")
	public void printMeassage3() {
		
	System.out.println("employee printed successfully for the third time .....");
		
	}
}
