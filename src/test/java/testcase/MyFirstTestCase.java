package testcase;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import base.BaseTest;
import utilities.ReadXLSdata;

public class MyFirstTestCase extends BaseTest{
	
	@Test(dataProviderClass = ReadXLSdata.class,dataProvider = "BVtestdata")
	public static void LoginTest(String username,String Password) throws InterruptedException
	{
		driver.findElement(By.xpath(locators.getProperty("signin_link"))).click();
		Thread.sleep(4000);
		driver.findElement(By.id(locators.getProperty("email_field"))).sendKeys(username);
		driver.findElement(By.xpath(locators.getProperty("next_button"))).click();
		Thread.sleep(4000);
		driver.findElement(By.id(locators.getProperty("pwd_field"))).sendKeys(Password);
		Thread.sleep(4000);
		/*
		 * driver.findElement(By.id("nextbtn")).click(); Thread.sleep(4000);
		 */
	}

}
