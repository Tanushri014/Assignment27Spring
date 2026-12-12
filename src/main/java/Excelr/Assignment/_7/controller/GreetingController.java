package Excelr.Assignment._7.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetingController {
	
	
	@GetMapping("/api/greeting")
	public String Greetings() {
		return "Hello, Spring Boot!";
	}

}
