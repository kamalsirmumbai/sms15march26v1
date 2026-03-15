package com.kamalsir.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.jdbc.core.JdbcTemplate;
import java.util.List;
import org.springframework.jdbc.core.BeanPropertyRowMapper;


@Repository
public class StudentDAO {
	@Autowired
	JdbcTemplate jt;

	public int ss(Student stu) {
		String sql = "insert into student values(?, ?, ?)";
		return jt.update(sql, stu.getRno(), stu.getName(), stu.getMarks());
	}

	public List<Student> gs() {
		String sql = "select rno, name, marks from student";
		return jt.query(sql, new BeanPropertyRowMapper<>(Student.class));
	}
	
	public int us(Student stu) {
		String sql = "update student set name = ? , marks = ? where rno = ?";
		return jt.update(sql, stu.getName(), stu.getMarks(), stu.getRno());
	}

	public int ds(int rno) {
		String sql = "delete from student where rno = ?";
		return jt.update(sql,  rno);
	}

}







