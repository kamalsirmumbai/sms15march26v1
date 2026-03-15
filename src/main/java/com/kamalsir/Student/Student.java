package com.kamalsir.Student;

public class Student {
	private Integer rno;
	private String name;
	private Integer marks;

	public Student() {
	}

	public Student(Integer rno, String name, Integer marks) {
		this.rno = rno;
		this.name = name;
		this.marks = marks;
	}

	public void setRno(Integer rno) {
		this.rno = rno;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setMarks(Integer marks) {
		this.marks = marks;
	}

	public Integer getRno() {
		return rno;
	}

	public String getName() {
		return name;
	}

	public Integer getMarks() {
		return marks;
	}

}













