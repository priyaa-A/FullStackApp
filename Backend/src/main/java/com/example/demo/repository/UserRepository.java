package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.project.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User,Long>
{
	User findByName(String name);   // Correct case
    User findByEmail(String email); 
}
