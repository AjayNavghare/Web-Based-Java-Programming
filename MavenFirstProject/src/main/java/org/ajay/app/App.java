package org.ajay.app;

import org.ajay.beans.Student;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    public static void main(String[] args) {
        
    	String configLoaction = "org/ajay/resources/applicationContext.xml";
    	ApplicationContext context = new ClassPathXmlApplicationContext(configLoaction);
    	
    	Student std = context.getBean(Student.class);
    	
    	std.display();
    }
}
