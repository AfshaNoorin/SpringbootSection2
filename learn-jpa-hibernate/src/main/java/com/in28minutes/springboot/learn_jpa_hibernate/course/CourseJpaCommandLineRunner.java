package com.in28minutes.springboot.learn_jpa_hibernate.course;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.in28minutes.springboot.learn_jpa_hibernate.course.jpa.CourseJpaRepository;
import com.in28minutes.springboot.learn_jpa_hibernate.course.springDataJpa.CourseSpringDataJpaRepository;

@Component
public class CourseJpaCommandLineRunner implements CommandLineRunner{
	
//	@Autowired
//	private CourseJdbcRepository courseJdbcRepository;
	
//	@Autowired
//	private CourseJpaRepository courseJpaRepository;
	
	@Autowired
	private CourseSpringDataJpaRepository courseSpringDataJpaRepository;
	
	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
		
		
		courseSpringDataJpaRepository.save(new Course(1,"Learn AWS Now!!","in28minutes"));
		courseSpringDataJpaRepository.save(new Course(2,"Learn Devops Now!!","in28minutes"));
		courseSpringDataJpaRepository.save(new Course(3,"Learn Azure Now!!","in28minutes"));
		
		courseSpringDataJpaRepository.deleteById(1l);
		
		System.out.println(courseSpringDataJpaRepository.findById(2l));
		System.out.println(courseSpringDataJpaRepository.findById(3l));
		
		System.out.println(courseSpringDataJpaRepository.findAll());
		
		System.out.println(courseSpringDataJpaRepository.count());
		
		System.out.println(courseSpringDataJpaRepository.findByAuthor("in28minutes"));


	}

}
