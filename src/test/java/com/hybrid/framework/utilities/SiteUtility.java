package com.hybrid.framework.utilities;


	import java.time.Duration;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.edge.EdgeDriver;
	import org.openqa.selenium.firefox.FirefoxDriver;
	import org.openqa.selenium.ie.InternetExplorerDriver;
	import org.openqa.selenium.remote.RemoteWebDriver;
	import org.openqa.selenium.safari.SafariDriver;
	import org.openqa.selenium.support.ui.FluentWait;

	public class SiteUtility {

		public static RemoteWebDriver driver;

		public RemoteWebDriver openBrowser(String browsername)
		{
			if(browsername.equalsIgnoreCase("chrome"))
			{
				driver=new ChromeDriver();
			}
			else if(browsername.equalsIgnoreCase("edge"))
			{
				System.setProperty("webdriver.edge.driver", "C:\\Users\\RAMI ReddY\\Desktop\\Old Apple\\Batches\\Batch14\\edgedriver_win64\\msedgedriver.exe");
				driver=new EdgeDriver();
			}
			else if(browsername.equalsIgnoreCase("firefox"))
			{
				System.setProperty("webdriver.gecko.driver", "C:\\Users\\RAMI ReddY\\Desktop\\Old Apple\\Batches\\Batch14\\geckodriver-v0.34.0-win64\\geckodriver.exe");
				
				driver=new FirefoxDriver();
			}
			else if (browsername.equalsIgnoreCase("safari"))
			{
				driver = new SafariDriver();
			}         
			else if(browsername.equalsIgnoreCase("ie"))
			{
				driver=new InternetExplorerDriver();
			}
			else 
			{
				System.out.println("Entered wrong browser name");
			}

			return driver;
		}

		//close browser
		public void closeBrowser(RemoteWebDriver driver)
		{

			driver.close();
		}

		//close all browsers
		public void closeAllBrowsers(RemoteWebDriver driver)
		{

			driver.quit();
		}
		
		//waiting time
		public void waitingTime(long wait) throws Exception
		{
			Thread.sleep(wait);
		}
		
		//switch To Frame
		
		
		public void switchToFrame(RemoteWebDriver driver, int index)
		{
		driver.switchTo().frame(index);
		}
		
		
		public FluentWait<RemoteWebDriver> defineWait(RemoteWebDriver driver, int max, int intervalTime)
		{
		
		FluentWait<RemoteWebDriver> wait = new FluentWait<RemoteWebDriver>(driver);
		wait.withTimeout(Duration.ofSeconds(max));// maximum waiting time
		wait.pollingEvery(Duration.ofSeconds(intervalTime)); // interval time
		return wait;
		}
		
		public void enterText(WebElement e, String text)
		{
			e.sendKeys(text);
		}
		
		
		public void clickELement(WebElement e)
		{
			if(e.isDisplayed())
			{
				System.out.println("Element is displayed");
				if (e.isEnabled())
				{
					System.out.println("Element is enabled");
					e.click();
				}
				else
				{
					System.out.println("Element is not enabled");
				}
			}
			else
			{
				System.out.println("Element is not displayed");
			}
		}
		
		
		public void clickOnElement(String locator)
		{
			driver.findElement(By.xpath(locator)).click();
		}
		
		
		
	}



