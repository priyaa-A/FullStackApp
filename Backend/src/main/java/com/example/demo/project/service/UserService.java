package com.example.demo.project.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.project.entity.Login;
import com.example.demo.project.entity.LoginResponse;
import com.example.demo.project.entity.User;
import com.example.demo.repository.LoginRepository;
import com.example.demo.repository.UserRepository;

@Service
public class UserService {
	@Autowired
	UserRepository userRepository;
	
	@Autowired
	LoginRepository loginRepository;

	//register details
	public void addUser(User user)
	{
		userRepository.save(user);
	}
    
	//login details
	
	public void addLogin(Login login) 
	{
		loginRepository.save(login);
	}
	
	//login check
	public LoginResponse LoginCheck(Login login) {
	    User user = userRepository.findByEmail(login.getEmail());

	    if (user == null) {
	        return new LoginResponse("User not found, please register first");
	    }

	    if (user.getPassword().equals(login.getPassword())) {
	        loginRepository.save(login);
	        
	        String roleStr = user.getRole() != null ? user.getRole().toString() : null;
	        // Return message + role for frontend
	        return new LoginResponse("Welcome " + user.getName(), user.getRole().toString());
	    } else {
	        return new LoginResponse("Password does not match, Please enter valid password");
	    }
	}



	public List<User>getAllUsers() {
		
		return userRepository.findAll();
	}

	
	

}
