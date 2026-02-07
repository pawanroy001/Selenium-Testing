package com.coforge.AutomationTestPractice;

package com.coforge.AutomationTestPractice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class MavenTestAutomation {
	
	WebDriver driver;
	String chromeBaseUrl = "https://www.selenium.dev/";
	String FirefoxBaseUrl = "https://www.hollandandbarrett.com/";
	String edgeBaseUrl = "https://testng.org/";
	
	
	
	
	
	@Test(priority = 2)
	
	public void chromeBrowserTest() {
		driver = new ChromeDriver();
		driver.get(chromeBaseUrl);
		driver.manage().window().maximize();
		
		String expectedResult = "Selenium";
		String actualResult = driver.getTitle()
;
		String url = driver.getCurrentUrl();
		int urlLength = url.length();
		
//		System.out.println("Actual title:"+actualResult);
		
		System.out.println("Curr URL :"+url);
		System.out.println("url Length: "+urlLength);
		
		
		if(actualResult.equals(expectedResult)) {
			System.out.println("Title matched: Test Script Passed: Did a wonderFul JOb....");
		}else {
			System.out.println("Title Matched: Test Script Failed:");
		}
		
		String actualURL = url;
		String expectedURL = driver.getCurrentUrl();
		driver.navigate().refresh();
		
		
		if(actualURL.equals(expectedURL)) {
			System.out.println("URL Matched : Test Script Passed: DID a Great Job...");
		}else {
			System.out.println("URL not matched: Test script Failed");
			
			
		}
		
		if(chromeBaseUrl.length() == urlLength) {
			System.out.println("Length of String is Matched....");
		}
		System.out.println("===============================");
		driver.quit();
		
		
		
	}
	@Test(priority  = 1)
    public void fireFoxBrowserTest() {
		driver = new FirefoxDriver();
		driver.get(FirefoxBaseUrl);
		driver.manage().window().maximize();
		
		String expectedResult = "Holland & Barrett - The UK's Leading Health & Wellness Store";
		String actualResult = driver.getTitle()
;
		String url = driver.getCurrentUrl();
		int urlLength = url.length();
		
//		System.out.println("Actual title:"+actualResult);
		
		System.out.println("Curr URL :"+url);
		System.out.println("url Length: "+urlLength);
		
		
		if(actualResult.equals(expectedResult)) {
			System.out.println("Title matched: Test Script Passed: Did a wonderFul JOb....");
		}else {
			System.out.println("Title Matched: Test Script Failed:");
		}
		
		String actualURL = url;
		String expectedURL = driver.getCurrentUrl();
		driver.navigate().refresh();
		
		
		if(actualURL.equals(expectedURL)) {
			System.out.println("URL Matched : Test Script Passed: DID a Great Job...");
		}else {
			System.out.println("URL not matched: Test script Failed");
			
			
		}
		
		if(chromeBaseUrl.length() == urlLength) {
			System.out.println("Length of String is Matched....");
		}
		
		System.out.println("===============================");
		driver.quit();
		
		
		
		
	}
	@Test(priority = 0)
    public void edgeBrowserTest() {
    	driver = new EdgeDriver();
		driver.get(edgeBaseUrl);
		driver.manage().window().maximize();
		
		String expectedResult = "TestNG Documentation";
		String actualResult = driver.getTitle()
;
		String url = driver.getCurrentUrl();
		int urlLength = url.length();
		
//		System.out.println("Actual title:"+actualResult);
		
		System.out.println("Curr URL :"+url);
		System.out.println("url Length: "+urlLength);
		
		
		if(actualResult.equals(expectedResult)) {
			System.out.println("Title matched: Test Script Passed: Did a wonderFul JOb....");
		}else {
			System.out.println("Title Matched: Test Script Failed:");
		}
		
		String actualURL = url;
		String expectedURL = driver.getCurrentUrl();
		driver.navigate().refresh();
		
		
		if(actualURL.equals(expectedURL)) {
			System.out.println("URL Matched : Test Script Passed: DID a Great Job...");
		}else {
			System.out.println("URL not matched: Test script Failed");
			
			
		}
		
		if(chromeBaseUrl.length() == urlLength) {
			System.out.println("Length of String is Matched....");
		}
		
		System.out.println("===============================");
		driver.quit();
	
    }
	

}

