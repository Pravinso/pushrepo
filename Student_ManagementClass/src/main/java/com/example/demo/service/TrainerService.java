package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.TrainerDto;
import com.example.demo.entity.Trainer;

public interface TrainerService {
	void createTrainer(TrainerDto dto);
	Trainer getTrainer(int id);
	void deleteTrainer(int id);
	List<Trainer>getAllTrainers();

}
