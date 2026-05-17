package com.assertionintestng;

import java.awt.Desktop.Action;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class OnMyntraProductTest {

	@Test
	public void VerifyCountOfTitleAndCategoryWhenfilterApplied() throws InterruptedException {
		FirefoxDriver driver = new FirefoxDriver();
		driver.get("https://www.myntra.com");
		WebElement menMenu = driver.findElement(By.xpath("(//a[@href=\"/shop/men\"])[1]"));
		Actions mouse = new Actions(driver);
		mouse.moveToElement(menMenu).perform();
		
		  Thread.sleep(2000);

		driver.findElement(By.xpath("//a[@href=\"/men-tshirts\"]")).click();
		driver.findElement(By.xpath("//div[@class=\"common-checkboxIndicator\"]")).click();
		String categoryCountInText = driver.findElement(By.xpath("(//span[@class=\"categories-num\"])[1]")).getText();
		System.out.println(categoryCountInText);
		 Pattern p = Pattern.compile("\\d+");
		  Matcher m = p.matcher(categoryCountInText);
		  
		   int catCount =0;
		   while (m.find()) {
			catCount =Integer.parseInt(m.group());
			
			 System.out.println(catCount);
		}
		
		 String titleCountInText = driver.findElement(By.xpath("//span[@class=\"title-count\"]")).getText();
		m = p.matcher(titleCountInText);
		
		 int titleCount =0;
		  while (m.find()) {
			  titleCount =Integer.parseInt(m.group());
			}
		 System.out.println(titleCount);
		 
      Assert.assertEquals(catCount, titleCount);

	}
}
