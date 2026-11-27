package com.springcore.stereotype;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;



public class App {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ApplicationContext context = new ClassPathXmlApplicationContext("com/springcore/stereotype/config.xml");
		
		Stere ref=context.getBean("stere",Stere.class);
		//System.out.println(ref);
		System.out.println(ref.hashCode());
		Stere ref1=context.getBean("stere",Stere.class);
		//System.out.println(ref);
		System.out.println(ref1.hashCode());
	}
}
