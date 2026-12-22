package org.ajay.main;

import org.ajay.entities.User;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App 
{
    public static void main( String[] args )
    {
    	
//    	User user1 = new User();
//    	
//    	user1.setName("Ajay");
//    	user1.setEmail("ajay@gmail.com");
//    	user1.setPassword("ajay@123");
//    	user1.setGender("Male");
//    	user1.setCity("Pune");
    	
    	
    	User user2 = new User();
    	
    	user2.setName("Aditya");
    	user2.setEmail("aditya@gmail.com");
    	user2.setPassword("aditya123");
    	user2.setGender("Male");
    	user2.setCity("Mumbai");
    	
    	
    
       
    	Configuration cfg = new Configuration();
    	
    	cfg.configure("org/ajay/config/hibernate.cfg.xml");
    	
    	SessionFactory sessionFactory = cfg.buildSessionFactory();
    	
    	Session session = sessionFactory.openSession();
    	
    	Transaction transaction = session.beginTransaction();
    	
    	// ----------- Insert Operation
    	
//    	try {
//    		session.save(user2);
//    		transaction.commit();
//    	}
//    	catch(Exception e) {
//    		
//    		transaction.rollback();
//    		e.printStackTrace();
//    	}
    	
    	
    	// ------------ Select operation -----------------
    	
//    	try {
//    		
//    		User user = session.get(User.class, 1);
//    		
//    		if(user != null) {
//    			System.out.println("Id : "+ user.getId());
//        		System.out.println("Name : " + user.getName());
//        		System.out.println("Email : " + user.getEmail());
//        		System.out.println("Password : " + user.getPassword());
//        		System.out.println("Gender : " + user.getGender());
//        		System.out.println("City : " + user.getCity());
//        	}
//    		else {
//    			System.out.println("User Not Found....");
//    		}
//    		}
//    	
//    	catch(Exception e) {
//    		e.printStackTrace();
//  	}
    	
// ----------- Update Operation  -------------------------
    	
    	
//    	try {
//    		
//    		User user = session.get(User.class, 2);
//    		user.setCity("Laur");
//    		session.saveOrUpdate(user);
//    		transaction.commit();
//    		
//    		System.out.println("User Deatils Update Successfully....");
//    	}
//    	catch(Exception e) {
//    		
//    		transaction.rollback();
//    		e.printStackTrace();
//    		System.out.println("User Deatils Failed to update....");
//    	}
    	
    	
    	
    	
// ----------- Delete Operation  -------------------------
    	
    	
    	try {
    		
    		User user = new User();
    		user.setId(1);
    		session.delete(user);
    		transaction.commit();
    		
    		System.out.println("User Deatils Delete Successfully....");
    	}
    	catch(Exception e) {
    		
    		transaction.rollback();
    		e.printStackTrace();
    		System.out.println("User Deatils Failed to Delete....");
    	}
    	
    }
}
