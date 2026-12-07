package com.jsp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Bus {

	@Value(value="127B")
	String busno;
	
	@Value(value="SRS Travels")
	String bname;
	
	@Autowired
	Passenger p;
}
