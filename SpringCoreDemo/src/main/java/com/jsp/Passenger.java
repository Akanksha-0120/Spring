package com.jsp;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Passenger {

	@Value(value="Sheela")
	String name;
	
	@Value(value="23")
	int age;
	
}
