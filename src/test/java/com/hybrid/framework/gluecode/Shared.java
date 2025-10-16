package com.hybrid.framework.gluecode;

import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.FluentWait;

import com.hybrid.framework.pages.ComposePage;
import com.hybrid.framework.pages.HomePage;
import com.hybrid.framework.pages.LoginPage;
import com.hybrid.framework.pages.LogoutPage;
import com.hybrid.framework.utilities.SiteUtility;


public class Shared {

	public RemoteWebDriver driver;
	public LoginPage lg;
	public HomePage hp;
	public ComposePage cp;
	public LogoutPage lop;
	public SiteUtility u;
	public FluentWait<RemoteWebDriver> w;
	
	
	
}
