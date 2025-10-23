package com.example.demo.project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.project.entity.User;
import com.example.demo.project.entity.Course;
import com.example.demo.project.entity.Login;
import com.example.demo.project.entity.LoginResponse;
import com.example.demo.project.entity.Register;
import com.example.demo.project.service.CourseService;
import com.example.demo.project.service.LoginService;
import com.example.demo.project.service.RegisterService;
import com.example.demo.project.service.UserService;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://127.0.0.1:5500")
public class UserController {
    @Autowired
    UserService userservice;
    
    @Autowired
    LoginService loginservice;
    
    @Autowired
    CourseService courseservice;
    
    @Autowired
    RegisterService registerservice;
    @PostMapping("/registerdetails")
    public String Register(@RequestBody User user) {
        user.setRole("student"); // 👈 Add this line
        userservice.addUser(user);
        return "Your Registration was Successful";
    }

    
    @PostMapping("/logindetails")
    public String Login(@RequestBody Login login)
    {
    	userservice.addLogin(login);
    	return "You logged in successful";
    	
    }
    @GetMapping("/loginget")
    public List<Login> getAllLogins() 
    {
        return loginservice.getAllLogins();
    }
    
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> loginUser(@RequestBody Login login) {
        LoginResponse response = userservice.LoginCheck(login);

        if (response.getMessage().startsWith("Welcome")) {
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
        }
    }
   
    @GetMapping("/register")
    
    public List<User> getAllUsers()
    {
    	return userservice.getAllUsers();
    }
    

    
    @PostMapping("/writecourses")
    public String addCourse(@RequestBody Course course) {
        courseservice.savecourse(course);
        return "Course Added Successfully";
    }

    		
    
    @GetMapping("/availablecourses")
    public List<Course> getAllavailableCourses()
    {
    	return courseservice.getAllCourse();
    }
    
    @GetMapping("/courseavailable/{courseId}")
    public ResponseEntity<Course> getCourseById(@PathVariable String courseId) {
        Course course = courseservice.getCourseById(courseId);
        if (course != null) {
            return ResponseEntity.ok(course);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    @PostMapping("/registeredStudents")
    public String registerCourse(@RequestBody Register register) {
        Register saved = registerservice.saveRegister(register);
        return "welcome "+saved.getName()+ " you are successfully enrolled!!!, Your Fee Balance is: " + saved.getBalancefees();
    }
    
    
    @GetMapping("/registerstudentsdetails")
    public List<Register> getAllregisteredStudents()
    {
    	return registerservice.getAllregisters();
    }
    
    
}    

    

