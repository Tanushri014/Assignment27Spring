package Excelr.Assignment._7.controller.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import Excelr.Assignment._7.model.Product;
import Excelr.Assignment._7.model.Student;

@Service
public class StudentService {
	
	
	//List to store temp student
	List <Student> stlst=new ArrayList<>();
	
	//in constructor 
	public StudentService() {
        stlst.add(new Student(1, "Radha", 18));
        stlst.add(new Student(2, "Krishna", 20));
        stlst.add(new Student(3, "Sita", 21));
    }
	public Optional<Student> ShowStudentWithId(int id) {
		return  stlst.stream().filter(s->s.getId()==id).findFirst();
		
	}
}
