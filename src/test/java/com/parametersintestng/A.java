package com.parametersintestng;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class A {

	@Test
	public void m1() {
		 System.out.println(" I am m1 method of A class");

	}
	
	 @Parameters(  {"x", "y"})
	@Test
	public void m2( int x, int y) {
		 System.out.println(" I am m2 method of A class");
		 
		  System.out.println("x: "+x +"\t"+"y: "+y);

	}
	@Test
	public void m3() {
		 System.out.println(" I am m3 method of A class");

	}
	@Test
	public void m4() {
		 System.out.println(" I am m4 method of A class");

	}
}
