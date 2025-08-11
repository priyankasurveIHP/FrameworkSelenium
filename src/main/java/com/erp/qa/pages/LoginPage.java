package com.erp.qa.pages;

import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;

import org.apache.poi.ss.usermodel.Footer;
import org.apache.xmlbeans.impl.xb.xsdschema.Public;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.erp.qa.base.TestBase;
import com.erp.qa.util.TestUtil;

public class LoginPage extends TestBase {
	//page factory
	@FindBy(id="TextBox1")
	WebElement usernametxt;
	
	@FindBy(id="TextBox2")
	WebElement passwordtxt;
	
	@FindBy(name="ddLocation")
	WebElement locationdropdown;
	
	@FindBy(name="ImageButton1")
	WebElement submitbtn;
	
	@FindBy(name="ImageButton38")
	WebElement confirmYesbtn;
	
	@FindBy(id="details-button")
	WebElement advancedbtn;
	
	@FindBy(id="proceed-link")
	WebElement sessionLink;
	
	@FindBy(css = "a[href='mainmenu.aspx']")
	WebElement MainMenu;
	
	public LoginPage()   
	{
		PageFactory.initElements(driver, this);
	}
	
	public void login(String un, String pwd) throws InterruptedException {
		

		TestUtil.waitForElementVisible(driver, usernametxt, 10);       
		usernametxt.sendKeys(un);
		passwordtxt.sendKeys(pwd);
		locationdropdown.click();		
		submitbtn.click();
		TestUtil.waitForAlert(driver, 10).accept();
	
		 TestUtil.SetImplicitWait(driver, 3);

		try {
			confirmYesbtn.click();
			TestUtil.waitForElementVisible(driver, submitbtn, 10); 
			submitbtn.click();
			TestUtil.waitForAlert(driver, 10).accept();
			
			
		} catch (NoSuchElementException e) {	
			System.out.println("Element not found: " + e.getMessage());
		}		
		}	
	public void sessionprivate() {
		try {
			if(advancedbtn.isDisplayed()&& sessionLink.isEnabled())
			{
				TestUtil.waitForElementVisible(driver, advancedbtn, 10); 
				advancedbtn.click();
				TestUtil.waitForElementVisible(driver, sessionLink, 10); 
				sessionLink.click();
			}
			
		} catch (Exception e) {

			System.out.println("Element not found: " + e.getMessage());
		}		
	}	
	public void MainMenuIconClick() throws InterruptedException
	{
		 			TestUtil.SetImplicitWait(driver, 4);		
					
					String ParentWindow = driver.getWindowHandle();				

			        // Wait and switch to the new pop-up browser window
					TestUtil.waitForNewWindow(driver, 2, 10);
					
			        for (String handle : driver.getWindowHandles())
			        {
			            if (!handle.equals(ParentWindow)) 
			            {
			            
			                driver.switchTo().window(handle);
			            //    System.out.println("Switched to window: " + driver.getTitle());
			                break;
			            }
			          }
			        
			        List<WebElement> frames = driver.findElements(By.tagName("frame"));
			       // System.out.println("frames are-: "+frames);
			        System.out.println("Total frames found: " + frames.size());

			        boolean footerFound = false;
			        for (int i = 0; i < frames.size(); i++) 
			        {
			            String frameName = frames.get(i).getAttribute("name");
			            System.out.println("Frame index " + i + " - name: " + frameName); 			          

			            if(frameName.equalsIgnoreCase("footer"))
			          
			            {
			                driver.switchTo().frame(frames.get(i));
			                System.out.println("Successfully switched to frame: footer");
			                footerFound = true;
			                break;
			            }
			        }
			        if (!footerFound) 
			        {
			            System.out.println("Frame 'footer' not found.");
			        }			        
			        TestUtil.waitForElementVisible(driver, MainMenu, 10); 					
					MainMenu.click();					
	}		
	}

	


