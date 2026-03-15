package com.kamalsir.Student;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin(origins="*")

public class StudentController {
	@Autowired
	StudentService service;

	@PostMapping("/ss")
	public String ss(@RequestBody Student stu){
		return service.ss(stu);
	}

	@GetMapping("/gs")
	public List<Student> gs(){
		return service.gs();
	}

	@PutMapping("/us")
	public String us(@RequestBody Student stu){
		return service.us(stu);
	}

	@DeleteMapping("/ds/{rno}")
	public String ss(@PathVariable int rno){
		return service.ds(rno);
	}
	
}