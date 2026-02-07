package com.coforge.dataproviders;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class TestDemo_DDT {
	public WebDriver driver;
	@Test(dataProvider = "EasyCalculation")
	public void Broswer(String username, String password) throws Exception{
		driver = Helper.startBrowser("Chrome");
		driver.get("https://www.hiox.com/login?referrer=easycalculation.com");
		Reusability.capturesScreenshot(driver,"step 1 login to EasyCalculation.com");
		driver.findElement(By.id("log_email")).sendKeys(username);
		driver.findElement(By.id("log_password")).sendKeys(password);
		driver.findElement(By.xpath("//input[@name='log_submit']")).click();
		Thread.sleep(5000);
		Reusability.capturesScreenshot(driver, "step 2. logout of the application");
		
		
		
	}
	@DataProvider(name = "EasyCalculation")
	public Object[][] passdata(){
		Object[][] data = new Object[4][2];
		
		data[0][0] = "875736343";
		data[0][1] = "pawanroy";
		
		data[1][0] = "3598473024";
		data[1][1] = "aks";
		
		
		data[2][0] = "473246434";
		data[2][1] = "pawanaks";
		return data;
		
	}
	

}
