package Excelr.Assignment._7.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import Excelr.Assignment._7.controller.service.StudentService;
import Excelr.Assignment._7.model.Product;
import Excelr.Assignment._7.model.Student;

@RestController
public class StudentController {
	
	
	@Autowired
	 StudentService studentService;
	
	@GetMapping("/students/{id}")
    public ResponseEntity<Student> getStudent(@PathVariable int id) {

        return studentService.ShowStudentWithId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
	
	

}
