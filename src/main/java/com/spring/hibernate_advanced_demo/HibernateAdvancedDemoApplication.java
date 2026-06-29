package com.spring.hibernate_advanced_demo;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.spring.hibernate_advanced_demo.dao.AppDao;
import com.spring.hibernate_advanced_demo.entity.Course;
import com.spring.hibernate_advanced_demo.entity.Instructor;
import com.spring.hibernate_advanced_demo.entity.InstructorDetail;

@SpringBootApplication
public class HibernateAdvancedDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(HibernateAdvancedDemoApplication.class, args);
	}
	
	@Bean
	CommandLineRunner commandLinerRunner(AppDao app) {
		return runner -> {
			createInstructor(app);
			//findInstructor(app);
			//deleteInstructor(app);
			//findInstructorDetail(app);
			//deleteInstructorDetail(app);
			//createInstructorWithCourses(app);
			//findInstructorWithCourses(app);
			findInstructorWithCoursesJoinFetch(app);
		};
	}
	
	
	//For creating Instructor
	private void createInstructor(AppDao app) {
        Instructor ins = new Instructor("Eren",
        								"Yeager",
        								"eren.yeager@example.com");
        InstructorDetail deets = new InstructorDetail("Attack on Titan",
        											  "Titan Hunting");
        
        // associate the objects
        ins.setInstructorDeets(deets);
        deets.setInstructor(ins);
        
        //save the instructor
        //This will also save the details object
        //Because of the CascadeType.ALL
        System.out.println("Saving instructor: " + ins);
        app.save(ins);
        
	}
	
	//For finding Instructor by Id
	private void findInstructor(AppDao app) {
		int id = 1;
		System.out.println("Find id: " + id);
		
		Instructor ins = app.findInstructorById(id);
		
		if (ins != null) {
	        System.out.println("Instructor found: " + ins);
	        System.out.println("Associated Details: " + ins.getInstructorDeets());
	    } else {
	        System.out.println("Could not find instructor with id: " + id);
	    }
	}
	
	//For Deleting Id
	private void deleteInstructor(AppDao app) {
		int id = 2;
		System.out.println("Delete id: " + id);
		
		app.deleteInstructorId(id);
		System.out.println("Deleted succesfully");
	}
	
	//Find Instructor details
	private void findInstructorDetail(AppDao app) {
		int id = 3;
		InstructorDetail inDeets = app.findInstructorDetailById(id);
		
		System.out.println("Details: " + inDeets);
		
		System.out.println("Instructor: " + inDeets.getInstructor());
	}
	
	//Delete Instructor Details
	private void deleteInstructorDetail(AppDao app) {
		int id = 1;
		System.out.println("Delete id: " + id);
		
		app.deleteInstructorDetail(id);
		System.out.println("Deleted succesfully!");
	}
	
	//Create Instructor with course
	private void createInstructorWithCourses(AppDao app) {
		Instructor ins = new Instructor("Greg",
										"Bangyay",
										"greg.bangyay@example.com");
		InstructorDetail deets = new InstructorDetail("Nihongo",
													  "Springkle dust");
		
		ins.setInstructorDeets(deets);
		
		Course course1 = new Course("Ilokano");
		Course course2 = new Course("Ibaloy");
		
		ins.add(course1);
		ins.add(course2);
		
		System.out.println("Course saved " + ins.getCourses());
		app.save(ins);
	}
	
	//Find instructor with courses
	private void findInstructorWithCourses(AppDao app) {
		int id = 1;
		System.out.println("Find instructor id: " + id);
		
		Instructor ins = app.findInstructorById(id);
		
		System.out.println("Instructor: " + ins);
		System.out.println("Courses: " + ins.getCourses());
	}
	
	//Find Courses for instructor
	private void findCoursesForInstructor(AppDao app) {
		int id = 1;
		
		System.out.println("Find instructor id: " + id);
		Instructor ins = app.findInstructorById(id);
		
		System.out.println("Instructor: " + ins);
		
		System.out.println("Course from id: " + id);
		List<Course> courses = app.findCoursesByInstructorId(id);
		
		ins.setCourses(courses);
		
		System.out.println(ins.getCourses());
		
	}
	
	//Join Fetch
	private void findInstructorWithCoursesJoinFetch(AppDao app) {
		int id = 1;
		System.out.println("Find instructor id: " + id);
		
		Instructor ins = app.findInstructorByIdJoinFetch(id);
		
		if (ins != null) {
	        System.out.println("Instructor: " + ins);
	        System.out.println("Courses: " + ins.getCourses());
	    } else {
	        System.out.println("Could not find Instructor or associated courses for ID: " + id);
	    }
	}
	
	//Update Instructor
	public void updateInstructor(AppDao app) {
		int id = 1;
		System.out.println("Find instructor id: " + id);
		
		Instructor ins = app.findInstructorById(id);
		
		ins.setLastName("Domantay");
		
		System.out.println("Updated!");
		app.update(ins);
	}
	
	//Delete Instructor Only
	public void deleteInstructorOnly(AppDao app) {
		int id = 1;
		System.out.println("Delete instructor: " + id);
		
		app.deleteInstructorById(id);
		System.out.println("Deleted successfully!");
	}
	
}