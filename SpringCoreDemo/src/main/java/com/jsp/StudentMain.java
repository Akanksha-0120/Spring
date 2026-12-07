package com.jsp;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class StudentMain {

	public static void main(String[] args) {
		ApplicationContext ac= new AnnotationConfigApplicationContext(DemoConfig.class);
		Student s=ac.getBean("student",Student.class);
		System.out.print("Name : "+s.name+" Age : "+s.age);

	}

}
