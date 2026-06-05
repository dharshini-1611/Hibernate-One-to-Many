package com.jspiders.OnetoMany.dao;

import java.util.List;

import com.jspiders.OnetoMany.entity.Course;
import com.jspiders.OnetoMany.entity.Institude;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Course_dao 
{
	public static void insertCourse(int Id, String c_name, String t_name) {
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("developer");
		EntityManager manager = factory.createEntityManager();
		EntityTransaction transaction = manager.getTransaction();
		
		
		Course c1=new Course();
		
		c1.setC_name(c_name);
		c1.setT_name(t_name);
		
		
		Institude i1 = manager.find(Institude.class, Id);
		List<Course> course = i1.getCourse();
		course.add(c1);
		i1.setCourse(course);
		
		 transaction.begin();
	     manager.persist(c1);
	       
	     transaction.commit();
		
	}
	

}
