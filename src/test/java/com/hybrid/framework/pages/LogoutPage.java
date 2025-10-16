package com.hybrid.framework.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LogoutPage {

	//locating webElements in Logout page
	@FindBy(xpath="//a[contains(@aria-label,'Google Account:')]")
	public WebElement ProfileIcon;
	
	
	@FindBy(xpath="//div[text()='Sign out']")
	public WebElement signoutButton;
	
	//constructor method for webElement in logout page
	
	public  LogoutPage (RemoteWebDriver driver) {
	
	//initisatizing the webelement using Page Factory class
		
		PageFactory.initElements(driver, this);
	}
	// opertionals on webelements
	
	public void clickOnProficleIcon() {
		ProfileIcon.click();
	}
	
	
	
	public void clickOnSignOutButton() {
		signoutButton.click();
	}
	
	
	
	
	
	
	
	
}
