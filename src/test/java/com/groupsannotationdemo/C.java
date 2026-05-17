package com.groupsannotationdemo;

import org.testng.annotations.Test;

public class C {

	
	@Test
	public void m1() {
		System.out.println("I am m1 method class C");
	}
	@Test
	public void m2() {
		System.out.println("I am m2 method class C");
	}
	@Test (groups = "Regression")
	public void m3() {
		System.out.println("I am m3 method class C");
	}
	@Test
	public void m4() {
		System.out.println("I am m4 method class C");
	}
}
