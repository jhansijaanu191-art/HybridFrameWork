package com.hybrid.framework.gluecode;

import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.FluentWait;

import com.hybrid.framework.pages.ComposePage;
import com.hybrid.framework.utilities.SiteUtility;


public class Shared {

	public RemoteWebDriver driver;
	public ComposePage obj;
	public SiteUtility u;
	public FluentWait<RemoteWebDriver> w;
	
	
}
