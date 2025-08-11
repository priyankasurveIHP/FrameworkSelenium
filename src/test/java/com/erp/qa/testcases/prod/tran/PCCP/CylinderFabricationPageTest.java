package com.erp.qa.testcases.prod.tran.PCCP;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.erp.qa.base.TestBase;
import com.erp.qa.pages.LoginPage;
import com.erp.qa.pages.prod.tran.PCCP.CylinderFabricationPage;
import com.erp.qa.util.TestUtil;

public class CylinderFabricationPageTest extends TestBase {
	
	    LoginPage loginPage;
	    CylinderFabricationPage  cylinderfabricationpage;

	    public CylinderFabricationPageTest() {
	        super(); // Calls TestBase constructor
	        
	    }

	    @BeforeMethod
	    public void setup() throws InterruptedException {
	        initialization(); // from TestBase
	        loginPage = new LoginPage(); // constructor should accept WebDriver
	        loginPage.sessionprivate();  // optional, depending on your 
	        loginPage.login(prop.getProperty("username"), prop.getProperty("password"));
	    	TestUtil.SetImplicitWait(driver, 4);
	        loginPage.MainMenuIconClick();

	        cylinderfabricationpage = new CylinderFabricationPage();
	    }
	    
	    @Test
	    public void testCylinderFabricationFeature()
	    {	    	
	    	cylinderfabricationpage.ProductionMenuClick();
	    	cylinderfabricationpage.ProdTransactionsMenuClick();
	    	cylinderfabricationpage.PCCPMenuClick();
	    	cylinderfabricationpage.CylinderFabricationMenuClick();	   
	    	cylinderfabricationpage.dateSelect();	    	
	    	cylinderfabricationpage.projectSelectDrop();
	    	cylinderfabricationpage.searchProduct();
	    }
	       

}
