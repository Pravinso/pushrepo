package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


import com.example.demo.dto.BatchDto;
import com.example.demo.entity.Batch;
import com.example.demo.service.BatchService;

@RestController
public class BatchController {
	
	
	
	@Autowired
	BatchService batchService;
	
	@PostMapping("/createbatch")
	public String createBatch(@RequestBody BatchDto batchDto)
	{
		 return batchService.createBatch(batchDto);
		
		
	}
	
	@DeleteMapping("deletebatch/{id}")
	String deleteBatch(@PathVariable int id)
	{
		batchService.deleteBatch(id);
		return "batchDeleted";
	}
	@GetMapping("/getbatch/{id}")
	public Batch getbatchById(@PathVariable int id)
	{
		return batchService.getBatchById(id);
	}
	
	@GetMapping("/getallbatches")
	public List<Batch>getBatches()
	{
		return batchService.getAllBatch();
	}

}
