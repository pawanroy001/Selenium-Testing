package com.radioButtons;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

public class RadioButtons {
	public WebDriver driver;
	@Test
	public void TestRadioButtons() throws Exception{
		driver = Helper.startBrowser("Edge");
		driver.navigate().to("https://testautomationpractice.blogspot.com/");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//input[@id='male']")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//input[@id='female']")).click();
		Thread.sleep(5000);
		driver.quit();
		
	}

}
