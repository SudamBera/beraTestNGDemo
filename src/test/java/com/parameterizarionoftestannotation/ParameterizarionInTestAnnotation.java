package com.parameterizarionoftestannotation;

import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Ignore;
import org.testng.annotations.Test;

public class ParameterizarionInTestAnnotation {
     
	@Test (invocationTimeOut =3000, invocationCount =2)
	public void m1() throws InterruptedException {
		System.out.println("I am a m1 method @testparameterization class");
      Thread.sleep(7000);
	}

	@Test()
	public void m2() {
		System.out.println("I am a m2 method @testparameterization class");

	}

	@Test()
	public void m3() {
		System.out.println("I am a m3 method @testparameterization class");

	}

	@Test
	public void m4() {
		System.out.println("I am a m4 method @testparameterization class");

	}

	@Test
	public void m5() {
		System.out.println("I am a m5 method @testparameterization class");

	}

	@Test
	public void m6() {
		System.out.println("I am a m6 method @testparameterization class");

	}
}
