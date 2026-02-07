package Utility;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import library.Reusability;

public class multiplesFramesDemoTest {
	public WebDriver driver;
	@Test
	public void Frames() throws Exception{
		
		driver = Helper.startBrowser("Chrome");
		driver.navigate().to("file:///C:/MultipleFrames/IFrames.html");
		Reusability.capturesScreenshot(driver,"1. Launch Appalication");

	driver.switchTo().frame("EasyCalculation");
	driver.get("https://www.login.hiox.com/login?referere=easycalculation.com");
	driver.manage().window().maximize();
		driver.findElement(By.id("log_email")).sendKeys("8541838252");
		driver.findElement(By.id("log_password")).sendKeys("pawanroy172004@gmail.com");
		driver.findElement(By.xpath("//input[@name = 'log summit']")).click();
		
		Reusability.capturesScreenshot(driver,"2. Launch Appalication");
		
		
		driver.navigate().to("https://www.selenium.dev/");
		driver.findElement(By.xpath("/html/body/a")).click();
				Thread.sleep(5000);
		driver.navigate().to("file:///C:/MultipleFrames/IFrames.html");
		driver.switchTo().frame("Swag Labs");
		driver.navigate().to("https://www.saucedemo.com/");
		driver.findElement(By.xpath("/html/body/")).click();
		Thread.sleep(5000);
		
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.name("password")).sendKeys("secret-suace");
		driver.findElement(By.xpath("//input[@id='login-button']")).click();
		Reusability.capturesScreenshot(driver,"1. Launch Appalication");

		
		driver.quit();
		
		
	}

}
