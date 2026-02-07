package com.esaycalc.TestCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.easycalc.Pages.esayCalc;

import library.Reusability;
import utility.Helper;

public class verifyLogin {
	public WebDriver driver;
	@Test
	public void CheckValidUser() {
		WebDriver driver = Helper.startBrowser("chrome","https://www.login.hiox.com/login?referrer=easycalculation.com");
		
		Reusability.capturesScreenshot(driver, "Step 1. Login done");
		
		esayCalc loginEasyCal = PageFactory.initElements(driver, esayCalc.class);
		loginEasyCal.login_easyCalc("8743575", "pawanroy");
		
		Reusability.capturesScreenshot(driver, "Step 2. Logout done");
		
		
	}
}
