package com.hybrid.framework.gluecode;

import com.hybrid.framework.pages.ComposePage;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDef_ComposePage {

	Shared sh;

	public StepDef_ComposePage(Shared x) {
		this.sh = x;
	}

	@When("Enter To address {string}")
	public void enter_to_address(String toaddress) {
		sh.cp.enterToAdress();

	}

	@When("Enter Subject {string}")
	public void enter_subject(String subject) {
		sh.cp.enterSubject();
	}

	@When("Enter Message {string}")
	public void enter_message(String message) {
		sh.cp.enterMessage();
	}

	@When("Click on Send button")
	public void click_on_send_button() {

		sh.cp.clickOnSendButton();
	}

	@Then("Verify email is sent successfully")
	public void verify_email_is_sent_successfully() {

	}
}
