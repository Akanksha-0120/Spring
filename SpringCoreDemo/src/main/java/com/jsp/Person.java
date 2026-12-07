package com.jsp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Person {

	@Value(value="Akku")
	String name;
	
	@Autowired
	Nokia n;
	
	@Autowired
	Samsung s;
	
	@Autowired
	@Qualifier(value= "nokiay")
	Phone ph;
	
}
