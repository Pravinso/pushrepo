package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.TrainerDto;
import com.example.demo.entity.Trainer;
import com.example.demo.repository.TrainerRepo;
@Service
public class TrainerServiceImpl  implements TrainerService{

	@Autowired
	TrainerRepo repo;
	@Override
	public void createTrainer(TrainerDto dto) {
	Trainer t=new Trainer();
	t.setName(dto.getName());
	t.setExperiance(dto.getExp());
	t.setSubject(dto.getSubject());
	t.setMbno(dto.getMbno());
	repo.save(t);
	
		
	}

	@Override
	public Trainer getTrainer(int id) {
		// TODO Auto-generated method stub
		 Optional<Trainer> trainer=repo.findById(id);
		 return trainer.get();
		
	}

	@Override
	public void deleteTrainer(int id) {
		// TODO Auto-generated method stub
		repo.deleteById(id);
	}

	@Override
	public List<Trainer> getAllTrainers() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

}
