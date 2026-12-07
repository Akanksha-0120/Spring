package com.jsp;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class FlowerMain {

	public static void main(String[] args) {
		ApplicationContext ac= new AnnotationConfigApplicationContext(DemoConfig.class);
		
		Flower f1=ac.getBean("flower", Flower.class);
		System.out.println("Address of f1 : "+f1);
		
		Flower f2=ac.getBean("flower", Flower.class);
		System.out.println("Address of f2 : "+f2);

	}

}
