package com.example.demo.service;

import java.util.List;



import com.example.demo.dto.BatchDto;
import com.example.demo.entity.Batch;
public interface BatchService {
	String createBatch(BatchDto batchDto);
	List<Batch>getAllBatch();
	Batch getBatchById(int id);
	String deleteBatch(int id);
	
	
	

}
