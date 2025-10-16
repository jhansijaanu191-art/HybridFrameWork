package com.hybrid.framework.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.hybrid.framework.gluecode.Shared;

public class HomePage {

	
	//webElements in homepage
	
	@FindBy(xpath="//div[text()='Compose']")
		public WebElement ComposeButton;

	 
	//constructor for homepage
	
	public HomePage (RemoteWebDriver driver) {
	PageFactory.initElements(driver, this);
	}
	
	//operator for webelements
	
	public void clickOnComposeButton() {
		ComposeButton.click();
	}
	
//	if (ComposeButton.isDisplayed()) 
//	{
//		System.out.println("Compose button is displayed");
//		if(ComposeButton.isEnabled()) {
//			System.out.println("Compose button is not enabled");
//			if(ComposeButton.isSelected()) {
//				System.out.println("Compose button is not selected");
//			}
//			else {
//				System.out.println("Compose button is not selected");
//			}
//		}
//		else {
//			System.out.println("Compose button is not disabled");
//		}
//	}
//	else {
//		System.out.println("Compose button is not displayed");
//	}
//	
//
//	}
	
	
		
	
	
	
	
	
	
	
	
}
