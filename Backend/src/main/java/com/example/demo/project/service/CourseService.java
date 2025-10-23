package com.example.demo.project.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.project.entity.Course;
import com.example.demo.repository.CourseRepository;

@Service
public class CourseService {
	@Autowired
	CourseRepository courserepository;

	public List<Course> getAllCourse() 
	{
		return courserepository.findAll();
	
	}

	

	public Course savecourse(Course course) 
	{
		return courserepository.save(course);
		
	}



	public Course getCourseById(String courseId) {
		
		return courserepository.findById(courseId).orElse(null);
	}
	

}
