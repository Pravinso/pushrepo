package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


import com.example.demo.dto.CourseDto;
import com.example.demo.entity.Course;
import com.example.demo.service.CourseService;



@RestController
public class CourseController {
	
	@Autowired
	CourseService courseService;
	
	@PostMapping("/createcourse")
	public String createCourese(@RequestBody CourseDto courseDto)
	{
		return courseService.createCourse(courseDto);
	}
	
	@DeleteMapping("course/{id}")
	public String deleteCourse(@PathVariable int id)
	{
		courseService.deleteCourse(id);
		return "course deleted";
	}
	
	@GetMapping("/getallcourses")
	public List<Course> getAllCoursers()
	{
		return courseService.getAllCourses();
	}
	

	
	@GetMapping("getcourse/{id}")
	public Course getCourseById(@PathVariable int id)
	{
		return courseService.getCourse(id);
	}

}
