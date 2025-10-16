package com.hybrid.framework.gluecode;

import org.testng.Assert;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDef_LogoutPage {
	Shared sh;

	public StepDef_LogoutPage(Shared x) {
		this.sh = x;
	}
      
         
	@When("Click on Profile icon")
	public void click_on_profile_icon() {
		sh.driver.switchTo().frame("account");  
		sh.lop.clickOnProficleIcon();
	}

	@When("Click on Sign out button")
	public void click_on_sign_out_button() {
		sh.lop.clickOnSignOutButton();
	}

	@Then("Verify user is logged out successfully")
	public void verify_user_is_logged_out_successfully() {
		String currentUrl = sh.driver.getCurrentUrl();
	    System.out.println("Current URL after logout: " + currentUrl);

	    Assert.assertTrue(currentUrl.contains("accounts.google.com"), 
	                      "User is not logged out successfully!");

	    System.out.println("User logged out successfully from Gmail.");
	}
}
