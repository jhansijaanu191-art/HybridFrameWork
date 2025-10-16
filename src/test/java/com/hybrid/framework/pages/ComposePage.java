package com.hybrid.framework.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ComposePage {


	//locate WebElements in compose page
    @FindBy(xpath="//div[@aria-label='To']/descendant::input") 
    public WebElement toAdressField;
	
    @FindBy(xpath="//input[@aria-label='Subject']") 
    public WebElement subjectField;
    
    @FindBy(xpath="//div[@aria-label='Message Body']") 
    public WebElement messageField;
    
    @FindBy(xpath="//div[text()='Send']") 
    public WebElement sendButton;
	
	
	
	//constructor for composepage calss
	public ComposePage (RemoteWebDriver driver) {
	
	//initiliziation of webelement of compose page using pagefactory
	PageFactory.initElements(driver, this);
	}
	
	//opertoring the elements in compose page
	
	public void enterToAdress() {
		toAdressField.sendKeys();
	}
	
	public void enterSubject() {
		subjectField.sendKeys();
	}
		
	
	public void enterMessage() {
		messageField.sendKeys();
	}
	
	public void clickOnSendButton() {
		sendButton.sendKeys();
	}
	
}
