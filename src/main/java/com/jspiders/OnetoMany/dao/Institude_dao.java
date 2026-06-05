package com.jspiders.OnetoMany.dao;

import java.util.List;

import com.jspiders.OnetoMany.entity.Course;
import com.jspiders.OnetoMany.entity.Institude;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Institude_dao 
{
	public static void insertInstitude(String i_name, long i_contact, String i_email) {
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("developer");
		EntityManager manager = factory.createEntityManager();
		EntityTransaction transaction = manager.getTransaction();
		
		Institude i1=new Institude();
        i1.setName(i_name);
        i1.setContact(i_contact);
        i1.setEmail(i_email);
        
       
        transaction.begin();
        manager.persist(i1);
       
        transaction.commit();
        
	}
	public static void findInstitude(int Id) 
	{
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("developer");
		EntityManager manager = factory.createEntityManager();
		
		Institude i = manager.find(Institude.class, Id);
		System.out.println(i.getId());
		System.out.println(i.getName());
		System.out.println(i.getContact());
		System.out.println(i.getEmail());
		
		List<Course> c_list = i.getCourse();
		for(Course c:c_list) {
			System.out.println(c.getId());
			System.out.println(c.getC_name());
			System.out.println(c.getT_name());
		}
		manager.close();
			
	}
	
	public static void updateInstitude(int Id, String i_name, long i_contact, String i_email) {
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("developer");
		EntityManager manager = factory.createEntityManager();
		EntityTransaction transaction = manager.getTransaction();
		
		Institude i3 = manager.find(Institude.class, Id);
		i3.setName(i_name);
		i3.setContact(i_contact);
        i3.setEmail(i_email);
        
       
	}

}
