package com.hybrid.framework.gluecode;

import com.hybrid.framework.pages.LoginPage;
import com.hybrid.framework.utilities.SiteUtility;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDef_LoginPage {

	Shared sh;

	public StepDef_LoginPage(Shared x) {
		this.sh = x;
	}

	@Given("When launch {string} browser")
	public void when_launch_browser(String browsername) throws Exception {

		sh.driver = sh.u.openBrowser(browsername);
		sh.wait(1000);
	}

	@When("Enter URL {string} in browser and maximize browser window")
	public void enter_url_in_browser_and_maximize_browser_window(String url) throws Exception {

		sh.driver.get(url);
		sh.u.wait(1000);
	}

	@Given("Wait for {string} seconds")
	public void wait_for_seconds(String waittime) throws Exception {
		int num = Integer.parseInt(waittime);
		sh.u.waitingTime(num * 1000);
	}

	@When("Enter email ID {string}")
	public void enter_email_id(String email) {
		sh.lg.enterEmailId();
	}

	@When("Click on Next button in email page")
	public void click_on_next_button_in_email_page() throws Exception {
		sh.lg.clickNextButtonInEmailPage();
		sh.u.waitingTime(1000);
	}

	@When("Enter password {string}")
	public void enter_password(String password) {
		sh.lg.enterPasswordInPasswordPage();
	}

	@When("Click on Next button in password page")
	public void click_on_next_button_in_password_page() throws Exception {
		sh.lg.clickNextButtonInPasswordPage();
		sh.u.waitingTime(1000);
	}

}
