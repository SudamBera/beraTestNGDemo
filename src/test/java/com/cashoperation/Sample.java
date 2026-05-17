package com.cashoperation;

import org.testng.annotations.Test;

@Test
public class Sample {
	@Test
	public void m11() {
		System.out.println("i am package of  src/test/java");
	}

	public void m2() {
		System.out.println("i am 2nd method without a @test annotation");
	}
}
