package com.jsp;

import org.springframework.stereotype.Component;

@Component
public class Nokia implements Phone {

	public void calling() {
		System.out.println("Calling from Nokia");
	}
}
