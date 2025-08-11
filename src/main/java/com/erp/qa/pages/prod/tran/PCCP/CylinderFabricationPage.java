package com.erp.qa.pages.prod.tran.PCCP;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.bidi.module.Browser;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.erp.qa.base.TestBase;
import com.erp.qa.util.TestUtil;

public class CylinderFabricationPage extends TestBase
{
	
	
	@FindBy(css = "a[href='newmenuleft.aspx?groupid=1008']")
	WebElement ProductionMenu;
	
	@FindBy(xpath = "//*[@id=\"rptgroups_ctl06_trsubgroup\"]/td/table/tbody/tr[2]/td/a")
	WebElement ProdTransactionsMenu;

	@FindBy(xpath = "//*[@id=\"rptcategory_ctl26_lnkcat\"]")
	WebElement PCCPMenu;
	
	@FindBy(xpath = "//*[@id=\"rptcategory_ctl27_tdmenu\"]/a")
	WebElement CylinderFabricationMenu;
	
	@FindBy(xpath = "/html/body/form/div[3]/table/tbody/tr[6]/td/input")
	WebElement closebtn;
	
	@FindBy(name = "ibtncal")
	WebElement dateCal;
	
	@FindBy (xpath = "//*[@id=\"ibtncal\"]")
	WebElement DateCal;
	
	@FindBy (xpath = "//*[@id=\"Calendar1\"]/tbody/tr[4]/td[4]/a")
	WebElement dateSelect;
	
	@FindBy(css = "#drpproject")
	WebElement projectDropdown;
	
	@FindBy(xpath = "//*[@id=\"ibtnfind\"]")
	WebElement searchProductIcon;
	
	@FindBy(name="txtproductcode")
	WebElement ProductNameTxt;
	
	@FindBy(name="btnsearch1")
	WebElement searchProductBtn;
	
	@FindBy(xpath="//*[@id=\"rptpipes_ctl02_pid\"]")
	WebElement SelectProductResult;
	
	
	@FindBy(xpath = "//*[@id=\"txtcylinder\"]")
	WebElement CylinderNoTxt;
	
	@FindBy(xpath = "//*[@id=\"btnsubmit\"]")
	WebElement submitBtn;
	
	@FindBy(xpath = "//*[@id=\"lblduplicatecores\"]")
	WebElement errorMsg; 
	
	@FindBy(xpath = "//*[@id=\"ibtnclose3\"]")
	WebElement CF_closeBtn;
	

	
	
	public void dateSelect() {
		  String mainWindow = driver.getWindowHandle();
		dateCal.click();

	    Set<String> allWindows = driver.getWindowHandles();
	    List<String> windowList = new ArrayList<>(allWindows);

	    System.out.println("All windows: " + windowList.size());

	    String latestWindow = windowList.get(windowList.size() - 1);  // Get last one
	    driver.switchTo().window(latestWindow);
	    System.out.println("✅ Switched to final window: " + driver.getTitle());
		dateSelect.click();
	    driver.switchTo().window(mainWindow);		    
	}
	
	public void projectSelectDrop()
	{		
		TestUtil.waitForElementClickable(driver, projectDropdown, 10);
		//TestUtil.SetImplicitWait(driver,8);
		Select sc=new Select(projectDropdown);
		sc.selectByVisibleText("Jath LIS DIR00273");		
	}
	
	
	public void searchProduct() {
		searchProductIcon.click();
		ProductNameTxt.sendKeys("PCP");
		searchProductBtn.click();
		SelectProductResult.click();
		for (int i = 1; i <= 2; i++) { // run for 10 attempts
		    String cylinderNo = String.format("Test%03d", i);
		   // CylinderNoTxt.clear();
		    CylinderNoTxt.sendKeys(cylinderNo);
		    submitBtn.click();
		
		 try {
				TestUtil.SetImplicitWait(driver, 3);		
		        // Locate the error message element
		       // WebElement errorMsg = driver.findElement(By.xpath("//div[contains(text(),'duplicate')]"));

		        if (errorMsg.isDisplayed()) {
		            System.out.println("Duplicate found for: " + cylinderNo + " -> Skipping");
		            continue; // Go to next number
		        }
		    } catch (NoSuchElementException e) {
		        System.out.println("Saved successfully: " + cylinderNo);
		    }
		}
		CF_closeBtn.click();
	
		
		
		
	}
	public CylinderFabricationPage()
	{
		PageFactory.initElements(driver, this);
	}
	
	public void ProductionMenuClick()
	{
		TestUtil.SetImplicitWait(driver, 10);
		driver.switchTo().defaultContent(); 
		driver.switchTo().frame("contents");		
		TestUtil.waitForElementVisible(driver, ProductionMenu, 10);
    	ProductionMenu.click();	   
}				
	public void ProdTransactionsMenuClick()
	{
		
		TestUtil.waitForElementVisible(driver, ProdTransactionsMenu, 10);
		ProdTransactionsMenu.click();	
		
	}
	public void PCCPMenuClick() {
		TestUtil.SetImplicitWait(driver, 4);
		driver.switchTo().defaultContent(); 	
		driver.switchTo().frame("main");		
		TestUtil.waitForElementVisible(driver, PCCPMenu, 10);	
		PCCPMenu.click();			
	}
	
	public void CylinderFabricationMenuClick() {
		TestUtil.waitForElementVisible(driver, CylinderFabricationMenu, 10);
	    CylinderFabricationMenu.click();
	    
	    TestUtil.SetImplicitWait(driver, 4);
	    String mainWindow = driver.getWindowHandle();
	    
	    // Wait for all 3 windows
	    TestUtil.waitForNewWindow(driver, 3, 10);
	    System.out.println("h2");

	    Set<String> allWindows = driver.getWindowHandles();
	    List<String> windowList = new ArrayList<>(allWindows);

	    System.out.println("All windows: " + windowList.size());

	    String latestWindow = windowList.get(windowList.size() - 1);  // Get last one
	    driver.switchTo().window(latestWindow);
	    System.out.println("✅ Switched to final window: " + driver.getTitle());
	    
	}	
		
	}

