package TestScroll;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class TestScrollUpDown {
	WebDriver driver;
	String url = "https://www.easemytrip.com/";
	@Test
	public void test() throws Exception {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(url);
		((JavascriptExecutor)driver).executeScript("scroll(0,1200)");
		Thread.sleep(6000);
		((JavascriptExecutor)driver).executeScript("Window.scroll(0,-1000)"," ");
		
	}

}
