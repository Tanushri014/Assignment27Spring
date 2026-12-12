package Excelr.Assignment._7.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class controller {
	
	@Value("${app.message}")
	private String msg;
	@GetMapping("/api/environment")
	public String EnvironmentCall() {
		return msg;
	}
	
	
	@Value("${app.welcome-message}")
	private String wmsg;
	@GetMapping("/api/welcome")
	
	public String welcome() {
		
		return wmsg;
	}
	

}
