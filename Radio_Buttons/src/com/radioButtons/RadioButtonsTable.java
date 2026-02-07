package com.radioButtons;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

public class RadioButtonsTable {
	
//WAP s selenium program using selenium web driver count no of radio buttons in easemytrip 
//and also print text of radio buttons.
	public WebDriver driver;
	@Test
	public void countRadioButtons()  throws Exception{
		int cnt = 0;
		driver = Helper.startBrowser("chrome");
		driver.navigate().to("https://www.easemytrip.com/");
		Thread.sleep(5000);
		driver.findElement(By.xpath("//input[@id='chkArmy']")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//input[@id='female']")).click();
		Thread.sleep(5000);
		driver.quit();
		
	}
	
	
}
