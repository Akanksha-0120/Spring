package usingXml;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class SampleMain {

	public static void main(String[] args) {
		
		ApplicationContext ac= new ClassPathXmlApplicationContext("ObjConfig.xml");
		
		Sample s=ac.getBean("mySample", Sample.class);
		
		s.test();
		
		System.out.println(s);

	}

}
