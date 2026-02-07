package com.objectRepo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.testng.annotations.Test;

public class ObjTestDemo {
	@Test
	public void ConfigFileReader() throws Exception {
		obj.utility.ConfigFileReader config = new obj.utility.ConfigFileReader();
		
		System.out.println("WebDriver.chrome.driver"+config.getChromePath());
		WebDriver driver = new ChromeDriver();
		
		driver.get(config.getAppURL());
		driver.manage().window().maximize();
		driver.findElement(By.id(config.UName())).sendKeys("7658303453");
		driver.findElement(By.id(config.PWord())).sendKeys("raghubn");
		
		Thread.sleep(5000);
		driver.findElement(By.xpath(config.signButton())).click();
		
		
		
		
		
	}

}
