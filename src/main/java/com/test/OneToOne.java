package com.test;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import com.connections.HibernateConnections;

public class OneToOne {
	
	public static void main(String[] args) {
		
		
		SessionFactory sf=HibernateConnections.getSessionFactory();
		Session s=sf.openSession();
		
		Aadhar aadhar=new Aadhar(789456123025L,"Nandan");
		User u1=new User(5,"Nandan",9874561230L,aadhar);
		aadhar.setUser(u1);
		s.beginTransaction();
		s.persist(u1);
		s.getTransaction().commit();
		
	}

}
