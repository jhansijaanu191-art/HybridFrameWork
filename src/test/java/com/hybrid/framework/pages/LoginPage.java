package com.hybrid.framework.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	//webElements
	
	@FindBy(xpath="//input[@type='email']")
	public WebElement emailField ;
	
	@FindBy(xpath="//span[text()='Next']")
	public WebElement nextButtonInEmailPage ;
	
	@FindBy(xpath="//input[@type='password']")
	public WebElement passwordField ;
	
	@FindBy(xpath="//span[text()='Next']")
	public WebElement nextButtonInPasswordPage;
	
	
	//Constructor
	public LoginPage(RemoteWebDriver driver) {	
	PageFactory.initElements(driver,this);
	}
	
	
	//Operators
	
	public void enterEmailId() {
		emailField.sendKeys();
	}
	
	public void clickNextButtonInEmailPage() {
		nextButtonInEmailPage.click();
	}
	
	public void enterPasswordInPasswordPage() {
		passwordField.sendKeys();
	}
	
	public void clickNextButtonInPasswordPage() {
		nextButtonInPasswordPage.click();
	}
	
}


