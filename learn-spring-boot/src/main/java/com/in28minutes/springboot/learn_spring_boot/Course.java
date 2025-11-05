package com.in28minutes.springboot.learn_spring_boot;

public class Course {
	
	int id;
	String courseName;
	String author;
	public Course(int id, String courseName, String author) {
		super();
		this.id = id;
		this.courseName = courseName;
		this.author = author;
	}
	public int getId() {
		return id;
	}
	public String getCourseName() {
		return courseName;
	}
	public String getAuthor() {
		return author;
	}
	@Override
	public String toString() {
		return "Course [id=" + id + ", courseName=" + courseName + ", author=" + author + "]";
	}

	

}
