package com.example.demo.controller;

import java.util.List;

//import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.User1;
import com.example.demo.service.UserService;
//import com.example.demo.service.UserServiceImpl;

@RestController
public class UserController {
	
	@Autowired
	UserService impl;
	
	@PostMapping("/user")
	public void addUser(@RequestBody User1 user)
	{
		impl.addUser(user);
	}
	
	@GetMapping("/all")
	public List<User1>getAllUser()
	{
		return impl.getAllUsers();
		
	}
	@GetMapping("user/{id}")
	public User1 getUser( @PathVariable int id)
	{
		return impl.getUserByid(id);
	}
	@DeleteMapping("/{id}")
	public void deleteUser(@PathVariable int id)
	{
		impl.deleteUser(id);
	}
	
	

	
}
