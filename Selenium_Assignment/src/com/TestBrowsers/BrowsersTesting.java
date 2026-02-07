package com.TestBrowsers;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class BrowsersTesting {
	
	WebDriver driver;
	String chromeBaseUrl = "https://opensource-demo.orangehrmlive.com";
	String FirefoxBaseUrl = "https://demo.opencart.com";
	String edgeBaseUrl = "http://www.bing.com";
	
	String chromeUrl2 = "https://www.freecrm.com";
	String firefoxUrl2 = "https://www.half.ebay.com";
	
	
	@Test(priority = 0)
	public void ChromeTest() {
		driver  = new ChromeDriver();
		driver.get(chromeBaseUrl);
		driver.manage().window().maximize();
		
		
		String PageTitle = driver.getTitle();
		String currUrl = driver.getCurrentUrl();
		int length = currUrl.length();
		
		
		
		System.out.println("CurrURL :"+currUrl);
		System.out.println("Page Title  :"+PageTitle);
		System.out.println("CurrURL Length :"+length);
		
		if(chromeBaseUrl.equals(currUrl)) {
			System.out.println(" URL Matched for chrome Browser link1 : Great Job Done.... ");
		}else {
			System.out.println("Failed to Match URL...Try Again..");
		}
		System.out.println("===========================================");
		driver.quit();
		
		
		
		
	}
	@Test(priority = 1)
    public void EdgeTest() {
		
		driver  = new EdgeDriver();
		driver.get(edgeBaseUrl);
		driver.manage().window().maximize();
		
		
		String PageTitle = driver.getTitle();
		String currUrl = driver.getCurrentUrl();
		int length = currUrl.length();
		
		
		
		System.out.println("CurrURL :"+currUrl);
		System.out.println("Page Title  :"+PageTitle);
		System.out.println("CurrURL Length :"+length);
		
		if(edgeBaseUrl.equals(currUrl)) {
			System.out.println(" URL Matched for firefox Browser link 2 : Great Job Done.... ");
		}else {
			System.out.println("Failed to Match URL...Try Again..");
		}
		System.out.println("===========================================");
		driver.quit();
		
	}
	@Test(priority = 2)
    public void FirefoxTest() {
		
		driver  = new FirefoxDriver();
		driver.get(FirefoxBaseUrl);
		driver.manage().window().maximize();
		
		
		String PageTitle = driver.getTitle();
		String currUrl = driver.getCurrentUrl();
		int length = currUrl.length();
		
		
		
		System.out.println("CurrURL :"+currUrl);
		System.out.println("Page Title  :"+PageTitle);
		System.out.println("CurrURL Length :"+length);
		
		if(FirefoxBaseUrl.equals(currUrl)) {
			System.out.println(" URL Matched for   Edge Browser link3 : Great Job Done.... ");
		}else {
			System.out.println("Failed to Match  URL...Try Again..");
		}
		System.out.println("===========================================");
		driver.quit();
	
    }
	@Test(priority = 3)
    public void ChromeTest2() {
		
		driver  = new ChromeDriver();
		driver.get(chromeUrl2);
		driver.manage().window().maximize();
		
		
		String PageTitle = driver.getTitle();
		String currUrl = driver.getCurrentUrl();
		int length = currUrl.length();
		
		
		
		System.out.println("CurrURL :"+currUrl);
		System.out.println("Page Title  :"+PageTitle);
		System.out.println("CurrURL Length :"+length);
		
		if(chromeUrl2.equals(currUrl)) {
			System.out.println(" URL Matched for chrome Browser link4 : Great Job Done.... ");
		}else {
			System.out.println("Failed to Match URL ...Try Again..");
		}
		System.out.println("===========================================");
		driver.quit();
	
    }
	@Test(priority = 4)
    public void FirefoxTest2() {
		
		driver  = new FirefoxDriver();
		driver.get(firefoxUrl2);
		driver.manage().window().maximize();
		
		
		String PageTitle = driver.getTitle();
		String currUrl = driver.getCurrentUrl();
		int length = currUrl.length();
		
		
		
		System.out.println("CurrURL :"+currUrl);
		System.out.println("Page Title  :"+PageTitle);
		System.out.println("CurrURL Length :"+length);
		
		if(firefoxUrl2.equals(currUrl)) {
			System.out.println(" URL Matched for firefox Browser link5 : Great Job Done.... ");
		}else {
			System.out.println("Failed to Match URL ...Try Again..");
		}
		System.out.println("===========================================");
		driver.quit();
	
    }
	
	

}
