package com.example.StudentDemo;

import javax.persistence.Entity;
import javax.persistence.Id;


@Entity

public class Student {

	@Id

	private int stdId;

	private String studentName;

	private String email;

	private String course;

	private int age;

	
	public void setId(int stdId) {

		this.stdId = stdId;

	}


	public void setName(String studentName) {

		this.studentName = studentName;

	}

	public void setEmail(String email) {

		this.email = email;

	}

	public void setCourse(String course) {

		this.course = course;

	}
	
	public void setAge(int age) {

		this.age = age;

	}

	public int getId() {

		return stdId;

	}

	public String getName() {

		return studentName;

	}

	
	public String getEmail() {

		return email;

	}

	public String getCourse() {

		return course;
	}

	public int getAge() {

		return age;

	}
}
