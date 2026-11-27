package com.prototype;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ApplicationContext context = new ClassPathXmlApplicationContext("com/prototype/config.xml");
		
		//Stere ref=context.getBean("stere",Stere.class);

		//System.out.println(ref.hashCode());
		//Stere ref1=context.getBean("stere",Stere.class);
		
		//System.out.println(ref1.hashCode());
		
		Stere ref=context.getBean("scope",Stere.class);

		System.out.println(ref.hashCode());
		Stere ref1=context.getBean("scope",Stere.class);
		
		System.out.println(ref1.hashCode());
	}
}

