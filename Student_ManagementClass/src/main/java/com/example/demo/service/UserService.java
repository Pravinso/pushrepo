package com.example.demo.service;

import java.util.List;

import com.example.demo.entity.User1;

public interface UserService {
void addUser(User1 user);
List<User1>getAllUsers();
User1 getUserByid(int id);
void deleteUser(int id);


}
