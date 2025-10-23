package com.example.demo.project.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.project.entity.Login;
import com.example.demo.repository.LoginRepository;

@Service
public class LoginService {
	@Autowired
	LoginRepository loginRepository;

	public List<Login> getAllLogins() {
		
		return loginRepository.findAll();
	}

	
	
	

}
