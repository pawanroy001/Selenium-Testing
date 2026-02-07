package com.coforge.testNG;


import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class TestNGTests {

    @Test
    public void chromeTest() {
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://www.selenium.dev/");
        driver.manage().window().maximize();
        driver.quit();
    }

//    @Test
//    public void firefoxTest() {
//        FirefoxDriver driver = new FirefoxDriver();
//        driver.get("https://www.selenium.dev/");
//        driver.manage().window().maximize();
//        driver.quit();
//    }
//
//    @Test
//    public void edgeTest() {
//        EdgeDriver driver = new EdgeDriver();
//        driver.get("https://www.selenium.dev/");
//        driver.manage().window().maximize();
//        driver.quit();
//    }
}
