package com.spring.hibernate_advanced_demo.dao;

import java.util.List;

import org.springframework.stereotype.Repository;

import com.spring.hibernate_advanced_demo.entity.Course;
import com.spring.hibernate_advanced_demo.entity.Instructor;
import com.spring.hibernate_advanced_demo.entity.InstructorDetail;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;

@Repository
public class AppDaoImplement implements AppDao {
	
	private EntityManager em;
	
	public AppDaoImplement(EntityManager em) {
		this.em = em;
	}
	
	@Override
	@Transactional
	public void save(Instructor theInstructor) {
		em.persist(theInstructor);
	}
	
	@Override
	public Instructor findInstructorById(int theId) {
		return em.find(Instructor.class, theId);
	}
	
	@Override
	@Transactional
	public void deleteInstructorId(int theId) {
		Instructor in = em.find(Instructor.class, theId);
		
		em.remove(in);
	}
	
	@Override
	public InstructorDetail findInstructorDetailById(int theId) {
		return em.find(InstructorDetail.class, theId);
	}
	
	@Override
	@Transactional
	public void deleteInstructorDetail(int theId) {
		InstructorDetail deets = em.find(InstructorDetail.class, theId);
		
		if (deets != null) {
			if (deets.getInstructor() != null) {
				deets.getInstructor().setInstructorDeets(null);
			}
		em.remove(deets);
		}
	}
	
	@Override
	public List<Course> findCoursesByInstructorId(int theId) {
		
		TypedQuery<Course> query = em.createQuery(
								"FROM Course WHERE instructor.id=:data", Course.class);
		query.setParameter("data", theId);
		
		List<Course> courses = query.getResultList();
		return courses;
	}
	
	@Override
	public Instructor findInstructorByIdJoinFetch(int theId) {
		TypedQuery<Instructor> query = em.createQuery(
				"SELECT i from Instructor i "
				+ "JOIN FETCH i.courses "
				+ "JOIN FETCH i.instructorDeets "
				+ "WHERE i.id=:data",
				Instructor.class);
		query.setParameter("data", theId);
		
		try {
	        return query.getSingleResult();
	    } catch (jakarta.persistence.NoResultException e) {
	        System.out.println("No instructor with courses found for ID: " + theId);
	        return null;
	    }	
	}
	
	@Override
	@Transactional
	public void update(Instructor in) {
		em.merge(in);
	}
	
	@Override
	@Transactional
	public void deleteInstructorById(int theId) {
		Instructor in = em.find(Instructor.class, theId);
		
		List<Course> courses = in.getCourses();
		for(Course c: courses) {
			c.setInstructor(null);
		}	
		em.remove(in);
	}
	
}
