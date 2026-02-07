package Move_Hand_Over;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

import Utilities.Helper;
import library.Reusability;

public class MOuseMovementConcept {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = Helper.startBrowser("Chrome");
		driver.manage().deleteAllCookies();
		driver.get("https://www.easemytrip.com/");
		
		Reusability.capturesScreenshot(driver, "1 Launch EaseNyTrip");
		
		Actions action = new Actions (driver);
		action.moveToElement(driver.findElement(By.xpath("")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("")).click();
				
		Reusability.capturesScreenshot(driver, "2. Logout EaseNyTrip Application");
		Thread.sleep(2000);
		driver.quit();

	}

}
