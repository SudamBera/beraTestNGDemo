package com.assertionintestng;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertDemo {

	@Test
	public void SoftAssertM1() {

		String s = "Hello";
		String t = "Hi";
		String p = "Hello";

		SoftAssert softly = new SoftAssert();

		softly.assertEquals(s, t);// fail
		System.out.println("test");
		softly.assertEquals(s, p);// pass
		System.out.println("test1");
		softly.assertAll();

	}

}
