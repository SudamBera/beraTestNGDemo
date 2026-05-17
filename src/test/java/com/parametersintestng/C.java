package com.parametersintestng;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class C {

	@Parameters({"x","y"})
	@Test
	public void m1( int x, int y) {
		System.out.println(" I am m1 method of C class");
		
		System.out.println("x: "+x +"\t"+"y: "+y);
	}
	
	@Test
	public void m2() {
		System.out.println(" I am m2 method of C class");

	}
}
