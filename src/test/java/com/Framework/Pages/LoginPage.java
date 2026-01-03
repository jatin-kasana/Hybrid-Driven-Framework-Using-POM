package com.Framework.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage {
	WebDriver driver;
	//Create Constructor
	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}
	@FindBy(id = "log_email")
	WebElement Username;
	
	@FindBy(id = "log_password")
	WebElement Password;
	
	@FindBy(name = "log_submit")
	WebElement BtnLogin;
	
	//Create Method 
	public void LoginHRM(String uname, String pass) {
		Username.sendKeys(uname);
		Password.sendKeys(pass);
		BtnLogin.click();
	}
	
}
