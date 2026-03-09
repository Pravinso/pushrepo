package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


import com.example.demo.dto.TrainerDto;
import com.example.demo.entity.Trainer;
import com.example.demo.service.TrainerService;

@RestController
public class TrainerController {
	
	@Autowired
	TrainerService service;
	
	@PostMapping("createTrainer")
	
	public void createTrainer( @RequestBody TrainerDto dto)
	{
		service.createTrainer(dto);
	}
	
	@DeleteMapping("del/{id}")
	public void deleteTrainer(@PathVariable int id)
	{
		service.deleteTrainer(id);
	}
	
	@GetMapping("getTrainer/{id}")
	public Trainer getTrainer(@PathVariable int id)
	{
		return service.getTrainer(id);
	}
	
	@GetMapping("/alltrainer")
	public List<Trainer> getAllTrainers()
	{
		 return service.getAllTrainers();
		
	}
}
