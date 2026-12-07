package com.jsp;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
//@Primary
public class Samsung implements Phone{

	public void calling() {
		System.out.println("Calling from Samsung");
	}
}
