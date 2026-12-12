package Excelr.Assignment._7.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class QueryController {

	@GetMapping("/api/calculate-area")
	public ResponseEntity<?> calculateArea(@RequestParam int length,@RequestParam int width) {
		int area=0;
//		if(length>0&& width >0) {
//			 area =length*width;
//		}
		
		if(length<=0 ||width <=0) {
			return ResponseEntity.badRequest().body(Map.of("error", "length and width must be positive integers"));
		}
		return ResponseEntity.ok(Map.of("area", area));
	}
	
}
