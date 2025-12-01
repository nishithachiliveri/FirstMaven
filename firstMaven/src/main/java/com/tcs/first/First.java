package com.tcs.first;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class First {
	public void display() {
		System.out.println("displayed");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("jhsdofh");
//		First f = new First();
		ApplicationContext ap = new ClassPathXmlApplicationContext("config.xml");
		First f = (First) ap.getBean("first");
		f.display();

	}

}
