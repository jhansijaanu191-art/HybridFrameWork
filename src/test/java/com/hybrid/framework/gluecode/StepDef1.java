package com.hybrid.framework.gluecode;

import org.openqa.selenium.By;

import com.hybrid.framework.utilities.SiteUtility;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDef1 {

	Shared sh;
	public StepDef1(Shared x) {
		sh=x;
	}
	@Given("Launch {string} browser")
	public void launch_browser(String browsername) {
		sh.u=new SiteUtility();
	  sh.driver=sh. u.openBrowser( browsername);
	}

	@When("Enter URL {string} in browser and maximize browser window")
	public void enter_url_in_browser_and_maximize_browser_window(String string) {
	
	
	}

	@Then("Verify the title contains {string}")
	public void verify_the_title_contains(String string) {
	   
	}

	@When("Enter username {string} in email field and click Next")
	public void enter_username_in_email_field_and_click_next(String string) {
	   
	}

	@When("Enter password {string} in password field and click Next")
	public void enter_password_in_password_field_and_click_next(String string) {
	  
	}

	@Then("Verify login {string}")
	public void verify_login(String string) {
	   
	}

	@Then("Close browser window")
	public void close_browser_window() {
	    
	}


}
