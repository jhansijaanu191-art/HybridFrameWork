package com.hybrid.framework.gluecode;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDef_HomePage {

	Shared sh;
	public StepDef_HomePage(Shared x) {
		this.sh=x;
		
	}
	
	
	
	@Then("Verify Gmail home page is displayed")
	public void verify_gmail_home_page_is_displayed() {
	 sh.hp.ComposeButton.isDisplayed();
	}

	@Then("Verify Gmail home page is displayed")
	public void verify_gmail_home_page_is_enableded() {
	 sh.hp.ComposeButton.isEnabled();
	}

	@When("Click on Compose button")
	public void click_on_compose_button() {
	   sh.hp .clickOnComposeButton();
	}
}
