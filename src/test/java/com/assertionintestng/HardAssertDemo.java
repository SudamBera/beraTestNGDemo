package com.assertionintestng;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssertDemo {

	
	@Test
	public void HardAssertM1() {

		String s = "Hello";
		String t = "Hi";
		String p = "Hello";
		
		System.out.println("Test");
		Assert.assertEquals(s, t);
		Assert.assertTrue(false);
		
		 System.out.println("Test1");
		 Assert.assertEquals(s, p);

	}
}
