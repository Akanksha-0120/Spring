package com.jsp;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class DemoMain {

	public static void main(String[] args) {
		ApplicationContext ac= new AnnotationConfigApplicationContext(DemoConfig.class);
		
		Demo d=ac.getBean("demo",Demo.class);
		
		d.test();
		System.out.println(d);

	}

}
