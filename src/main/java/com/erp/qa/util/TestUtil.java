package com.erp.qa.util;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TestUtil {
	 static WebDriverWait wait;
	 public static void SetImplicitWait(WebDriver driver,int timeinSeconds)
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(timeinSeconds));
	}
	 
	 public static WebElement waitForElementVisible(WebDriver driver, WebElement element, int timeInSeconds)
	  {
	        wait = new WebDriverWait(driver, Duration.ofSeconds(timeInSeconds));
	        return wait.until(ExpectedConditions.visibilityOf(element));
	  }                               
	 
	 public static Alert waitForAlert(WebDriver driver, int timeInSeconds)
	    {
		     wait = new WebDriverWait(driver, Duration.ofSeconds(timeInSeconds));
		    return wait.until(ExpectedConditions.alertIsPresent());
		}
	
	   public static WebElement waitForElementClickable(WebDriver driver, WebElement element, int timeInSeconds) 
	   {
	        wait = new WebDriverWait(driver, Duration.ofSeconds(timeInSeconds));
	        return wait.until(ExpectedConditions.elementToBeClickable(element));
	    }
	   
	   public static void waitForNewWindow(WebDriver driver, int expectedWindowCount, int timeoutInSeconds) 
	    {
		    new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds))
		        .until(webDriver -> webDriver.getWindowHandles().size() >= expectedWindowCount);
		}
	

}
