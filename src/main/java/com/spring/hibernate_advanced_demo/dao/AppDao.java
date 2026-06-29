package com.spring.hibernate_advanced_demo.dao;

import java.util.List;

import com.spring.hibernate_advanced_demo.entity.Course;
import com.spring.hibernate_advanced_demo.entity.Instructor;
import com.spring.hibernate_advanced_demo.entity.InstructorDetail;

public interface AppDao {
	void save(Instructor theInstructor);
	Instructor findInstructorById(int theId);
	void deleteInstructorId(int theId);
	InstructorDetail findInstructorDetailById(int theId);
	void deleteInstructorDetail(int theId);
	List<Course> findCoursesByInstructorId(int theId);
	Instructor findInstructorByIdJoinFetch(int theId);
	void update(Instructor in);
	void deleteInstructorById(int theId);
}
