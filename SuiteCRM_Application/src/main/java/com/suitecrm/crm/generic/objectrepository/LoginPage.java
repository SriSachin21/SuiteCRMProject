package com.suitecrm.crm.generic.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	public WebDriver driver;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements( driver,this);
	}

	@FindBy(id = "user_name")
	private WebElement username;

	@FindBy(id = "username_password")
	private WebElement password;

	@FindBy(id = "bigbutton")
	private WebElement loginbutton;


	public WebElement getLoginbutton() {
		return loginbutton;
	}
	public WebElement getUsername() {
		return username;
	}
	public WebElement getPassword() {
		return password;
	}

	//Business Utility
	public void loginToApp(String uname ,String pword) {
		username.clear();
		username.sendKeys(uname);
		password.clear();
		password.sendKeys(pword);
		loginbutton.click();

	}
}
