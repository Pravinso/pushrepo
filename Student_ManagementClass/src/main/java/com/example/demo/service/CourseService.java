package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.CourseDto;
import com.example.demo.entity.Course;

public interface CourseService {
	
	String createCourse(CourseDto courseDto);
	List<Course>getAllCourses();
	Course getCourse(int id);
	String deleteCourse(int id);
}
