package com.LearnFrameWorks.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage {
	//
	WebDriver driver;
	public esayCalc(WebDriver driver) {
		this.driver = driver;
	}
	@FindBy(id = "log_email")
	WebElement email;
	 
	@FindBy(name = "log_password")
	WebElement password;
	
	
	@FindBy(xpath = "//input[contains(@name,'log_sumbit')]")
	WebElement loginbtn;
	
	public void login_easyCalc(String uname,String pass) {
		email.sendKeys(uname);
		password.sendKeys(pass);
		LoginPage.click();
		
	}
