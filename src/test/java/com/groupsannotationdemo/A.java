package com.groupsannotationdemo;

import org.testng.annotations.Test;

public class A {

	
	
	@Test
	public void m1() {
		System.out.println("I am m1 method class A");
	}
	@Test (groups = "Regression")
	public void m2() {
		System.out.println("I am m2 method class A");
	}
	@Test
	public void m3() {
		System.out.println("I am m3 method class A");
	}
	@Test (groups = "Regression")
	public void m4() {
		System.out.println("I am m4 method class A");
	}
}
