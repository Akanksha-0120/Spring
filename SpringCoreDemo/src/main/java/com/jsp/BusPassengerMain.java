package com.jsp;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class BusPassengerMain {

	public static void main(String[] args) {
		ApplicationContext ac= new AnnotationConfigApplicationContext(DemoConfig.class);
		
		Bus b =ac.getBean("bus",Bus.class);
		
		System.out.println("Bus Details");
		System.out.println("Name : "+b.bname+" & Bus No. : "+b.busno);
		
		System.out.println("===========================================");
		
		System.out.println("Passenger Details");
		System.out.println("Name : "+b.p.name+" & Age : "+b.p.age);

	}

}
