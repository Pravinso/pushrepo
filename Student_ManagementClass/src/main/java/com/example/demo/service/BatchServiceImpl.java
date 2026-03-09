package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.BatchDto;
import com.example.demo.entity.Batch;
import com.example.demo.repository.BatchRepo;
@Service
public class BatchServiceImpl  implements BatchService{

	@Autowired
	BatchRepo batchRepo;
	@Override
	public String createBatch(BatchDto batchDto) {
		if(batchRepo.existsBybname(batchDto.getBname())) {
	        return "Batch already exists";
	    }
		Batch b=new Batch();
		//b.setBatchId(batchDto.getBatchId());
		b.setBname(batchDto.getBname());
		b.setCapacity(batchDto.getCapacity());
		b.setFees(batchDto.getFees());
		b.setMode(batchDto.getMode());
		b.setStartDate(batchDto.getStartDate());
		batchRepo.save(b);
		
		return "Batch Created"	;
		
	}

	@Override
	public List<Batch> getAllBatch() {
		// TODO Auto-generated method stub
		return batchRepo.findAll();
	}

	@Override
	public Batch getBatchById(int id) {
		// TODO Auto-generated method stub
		return batchRepo.findById(id).orElse(null);
		
		 
	}

	@Override
	public String deleteBatch(int id) {
		// TODO Auto-generated method stub
		batchRepo.deleteById(id);;
		return "Batch Deleted";
		
	}

}
