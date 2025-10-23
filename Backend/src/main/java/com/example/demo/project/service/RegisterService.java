package com.example.demo.project.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.project.entity.Course;
import com.example.demo.project.entity.Register;
import com.example.demo.repository.RegisterRepository;

@Service
public class RegisterService {
	@Autowired
	RegisterRepository registerrepository;
	
	@Autowired
	CourseService courseservice;

	public Register saveRegister(Register register) {
	    // Fetch course fees using courseId
	    Course course = courseservice.getCourseById(register.getCourseId());
	    double totalFees = course.getFees();

	    register.setFees(totalFees); // set the actual fees
	    register.setBalancefees(totalFees - register.getPayFees());
	    
	    return registerrepository.save(register);
	}

	public List<Register> getAllregisters() {
		return registerrepository.findAll();
	}


    
}
