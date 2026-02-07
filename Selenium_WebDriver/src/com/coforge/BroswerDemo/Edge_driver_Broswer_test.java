package com.coforge.BroswerDemo;

import org.openqa.selenium.edge.EdgeDriver;

public class Edge_driver_Broswer_test {
	public static void main(String[] args) {
		EdgeDriver driver = new EdgeDriver();
        driver.get("https://www.selenium.dev/");
        driver.manage().window().maximize();
        driver.quit();
		
	}

}
