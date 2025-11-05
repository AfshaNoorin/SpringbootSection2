package com.in28minutes.springboot.learn_spring_boot;

import java.util.Arrays;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CourseController {
	
	@GetMapping("/courses")
	public List<Course> getCourses()
	{
		List<Course> courses=Arrays.asList(new Course(1,"Learn AWS","in28mins")
				,new Course(2,"Learn Devops","in28mins")
				,new Course(3,"Azure","in28mins")
				,new Course(3,"GCP","in28mins"));
		return courses;
	}
	

}
