package com.jsp;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class PhoneMain {

	public static void main(String[] args) {
		ApplicationContext ac= new AnnotationConfigApplicationContext(DemoConfig.class);
		
		Person p=ac.getBean("person", Person.class);
		System.out.println("NAME : "+p.name);
		
		p.n.calling();
		p.s.calling();
		p.ph.calling();
	}
}
