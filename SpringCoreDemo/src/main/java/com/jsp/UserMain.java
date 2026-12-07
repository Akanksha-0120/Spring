package com.jsp;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class UserMain {

	public static void main(String[] args) {
    ApplicationContext ac= new AnnotationConfigApplicationContext(UserConfig.class);
		
		User u=ac.getBean("user",User.class);
		
		System.out.println(u);

	}

}
