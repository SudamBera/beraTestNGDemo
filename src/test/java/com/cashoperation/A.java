package com.cashoperation;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;


 @Listeners(MyListenersDemo.class)
public class A {
@Test
	public void m1() {
		System.out.println("i am m1 before class of A class");
		
		 Assert.assertEquals("Hi", "Hello");
	}

	@BeforeMethod
	public void m2() {
		System.out.println("i am before method annotation of class a ");
	}

	@Test
	public void m3() {
		System.out.println("i am  m3 method of  A clas");
	}
		@Test
		public void m4() {
			System.out.println("i am  m4 method of  A clas");
	}
}
