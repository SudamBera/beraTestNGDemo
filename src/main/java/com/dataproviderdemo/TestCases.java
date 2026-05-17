package com.dataproviderdemo;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.dataprovider.DataprovidersDemo;

public class TestCases {

	@Test(dataProvider = "Pincode Data", dataProviderClass = DataprovidersDemo.class)
	public void verifymixerderiverableforpincode(String pincode) {
		System.out.println(pincode);
		//Assert.assertFalse(pincode.contains("411"));
	}

}
