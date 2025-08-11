package com.erp.qa.testcases;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.erp.qa.base.TestBase;
import com.erp.qa.pages.LoginPage;

public class LoginPageTest extends TestBase {
  LoginPage loginPage;
  
  public LoginPageTest()   //child constructor
  {
	  super();     //It calls the constructor of the parent class, which is TestBase. 
	  
  }
  
  @BeforeMethod
  public void setup()
  {
	  initialization();	  
	  loginPage = new LoginPage();
  }
  
  @Test
  public void loginTest() throws InterruptedException
  {
	  
	  loginPage.sessionprivate();	 
	  loginPage.login(prop.getProperty("username"), prop.getProperty("password"));
	  loginPage.MainMenuIconClick();
  }
}
