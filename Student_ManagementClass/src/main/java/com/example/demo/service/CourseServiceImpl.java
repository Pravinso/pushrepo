package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.CourseDto;
import com.example.demo.entity.Course;
import com.example.demo.repository.CourseRepo;
@Service
public class CourseServiceImpl  implements CourseService{

	@Autowired
	CourseRepo repo;
	@Override
	public String createCourse(CourseDto courseDto) {
		Course c=new Course();
		c.setId(courseDto.getId());
		c.setName(courseDto.getName());
		c.setSyllabus(courseDto.getSyllabus());
		c.setDiscription(courseDto.getDiscription());
		c.setDuration(courseDto.getDuration());
		repo.save(c);
		return "Course Created";
		// TODO Auto-generated method stub
		
	}

	@Override
	public List<Course> getAllCourses() {
		// TODO Auto-generated method stub
		return repo.findAll();
	}

	@Override
	public Course getCourse(int id) {
		// TODO Auto-generated method stub
		return repo.findById(id).orElse(null);
	}

	@Override
	public String deleteCourse(int id) {
		// TODO Auto-generated method stub
		 repo.deleteById(id);
		 return "Course Deleted";
	}

}
