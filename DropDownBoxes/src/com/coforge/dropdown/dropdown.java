package com.coforge.dropdown;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import Utilities.Helper;
//write a selenium program using webdriver count number of items in list box and print in console;
public class dropdown {
	public WebDriver driver;
	
	@Test
	public void FBlaunch() throws Exception{
		driver = Helper.startBrowser("Firefox");
		driver.navigate().to("https://testautomationpractice.blogspot.com/");
		
		WebElement country_dropdown = driver.findElement(By.id("country"));
		Select countryList = new  Select(country_dropdown);
		countryList.selectByIndex(9); // india;
		Thread.sleep(5000);
		
		
		WebElement option = countryList.getFirstSelectedOption();
		String countryindex = option.getText();
		System.out.println(countryindex);
		
		List<WebElement> countrylist = countryList.getOptions();
		int total_country = countrylist.size();
		System.out.println("Total country in dropdown: "+ total_country);
		
		for(WebElement ele: countrylist) {
			String country_name = ele.getText();
			System.out.println("Country Name are :"+country_name);
		}
		driver.quit();
		
		
		
		
		
	}

}
