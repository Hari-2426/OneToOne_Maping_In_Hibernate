package com.connections;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.test.Aadhar;
import com.test.User;

public class HibernateConnections {
	
	public static SessionFactory sf=null;
	
	public static SessionFactory getSessionFactory()
	{
		if(sf==null)
		{
			Configuration cf=new Configuration();
			cf.configure();
			cf.addAnnotatedClass(User.class);
			cf.addAnnotatedClass(Aadhar.class);
			sf=cf.buildSessionFactory();
			return sf;
		}
		else return sf;
	}

}
