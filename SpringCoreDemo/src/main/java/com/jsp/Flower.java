package com.jsp;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
//@Scope(value="singleton") for same address means one object
@Scope(value="prototype")  //for different address means different object 
public class Flower {

}
