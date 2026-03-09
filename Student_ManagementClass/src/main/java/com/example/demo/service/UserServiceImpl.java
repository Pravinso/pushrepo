package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.User1;
import com.example.demo.repository.UserRepo;
@Service
public class UserServiceImpl  implements UserService{
	@Autowired
	UserRepo repo;

	@Override
	public void addUser(User1 user) {
		// TODO Auto-generated method stub
		repo.save(user);
		
	}

	@Override
	public List<User1> getAllUsers() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

	@Override
	public User1 getUserByid(int id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void deleteUser(int id) {
		// TODO Auto-generated method stub
		repo.deleteById(id);
	}

	

}
