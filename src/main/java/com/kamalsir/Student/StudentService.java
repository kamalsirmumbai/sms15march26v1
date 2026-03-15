package com.kamalsir.Student;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.dao.DuplicateKeyException;
import java.util.List;

@Service
public class StudentService {
	
	@Autowired
	StudentDAO dao;

	public String ss(Student stu) {
		try {
			dao.ss(stu);
			return "record created";
		}catch(DuplicateKeyException e) {
			return "rno already exists";
		} catch(Exception e) {
			return "issue " + e;
		}
	}
	

	public List<Student> gs() {
		return dao.gs();
	}

	public String us(Student stu) {
		try {
			dao.us(stu);
			return "record updated";
		} catch(Exception e) {
			return "issue " + e;
		}
	}

	public String ds(int rno) {
		try {
			dao.ds(rno);
			return "record deleted";
		} catch(Exception e) {
			return "issue " + e;
		}
	}

}





