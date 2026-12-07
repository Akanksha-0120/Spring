package com.jsp;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student {

	//assigning value through variable
	@Value(value="Akku")
	String name;
	
	@Value(value="25")
	int age;
	
}
