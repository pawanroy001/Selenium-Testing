package DDT_using_CSV;

import java.io.FileReader;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import au.com.bytecode.opencsv.CSVReader;

public class DDT_CSV {
	
	String csvPath = "C:\\CSV_test\test.csv";
	WebDriver driver;
	
	
	@BeforeTest
	public void setup() throws Exception{
		driver = Helper.startBrowser("chrome");
		driver.get("https://only-testing-blog.blogspot.com/2014/05/form.html");
		driver.navigate().refresh();
		Reusability.capturesScreenshot(driver, "Step 1 . Login to only-testing-blog Application");
		
	}
	@Test
	public void locatorsTestingBlog() throws Exception {
		CSVReader reader = new CSVReader(new FileReader(csvPath));
		String[] csvCell;
		while((csvCell = reader.readNext()) != null) {
			String FName = csvCell[0];
			String LName = csvCell[1];
			String Email = csvCell[2];
			String MNumb = csvCell[3];
			String CName = csvCell[4];
			
			driver.findElement(By.name("FirstName")).sendKeys(FName);
			driver.findElement(By.name("LastName")).sendKeys(LName);
			driver.findElement(By.name("EmailID")).sendKeys(Email);
			driver.findElement(By.name("MobNo")).sendKeys(MNumb);
			driver.findElement(By.name("Company")).sendKeys(CName);
			driver.findElement(By.xpath("//input[contains(@type,'sumbit')]")).click();
			driver.switchTo().alert().accept();
			Reusability.capturesScreenshot(driver, "Step 2 Refresh only - testing-blog-application");
			
		}
		reader.close();
		
	}
	@AfterMethod
	public void tearDown() {
		driver.quit();
	}

}
