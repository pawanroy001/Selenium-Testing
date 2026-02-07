package CrossBrowser;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.beust.jcommander.Parameters;
import org.testing.annotations.Parameters;

public class Cross_Browser_testing_TestNg {
	WebDriver driver;
	String baseUrl = "https://www.login.hiox.com/login?referrer=easycalculation.com";
	
	@Parameters("browserName")
	@BeforeTest
	public void setup(String browser) {
		System.out.println("Browser Name is :"+ browser);
		
		if (browser.equalsIgnoreCase("Chrome") || browser.equalsIgnoreCase("GC")
				|| browser.equalsIgnoreCase("Google Chrome")) {
			driver = new ChromeDriver();
			driver.manage().window().maximize();
		} else if (browser.equalsIgnoreCase("FF") || browser.equalsIgnoreCase("Firefox")
				|| browser.equalsIgnoreCase("Mozila")) {
			driver = new FirefoxDriver();
			driver.manage().window().maximize();
		} else if (browser.equalsIgnoreCase("Edge") || browser.equalsIgnoreCase("EG")
				|| browser.equalsIgnoreCase("Microsoft Edge")) {
			driver = new EdgeDriver();
			driver.manage().window().maximize();
		} else {
			System.out.println("Sorry this browser do not support");
		}
		
	}
	@Test
	public void BrowserTest() {
		driver.get(baseUrl);
		Reusability.capturesScreenshot(driver,"Step 1. Login to Easy Calculation");
		
		driver.findElement(By.id("log_email")).sendKeys("95768452");
		driver.findElement(By.id("log_password")).sendKeys("raghu");
		driver.findElement(By.xpath("//input[@name='log_sumbit']")).click();
		Reusability.capturesScreenshot(driver,"Step 2. Logout to Easy Calculation");
		
		
	}
	@AfterTest
	
	
	
}
