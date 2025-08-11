package com.erp.qa.base;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

import javax.swing.UIManager.LookAndFeelInfo;
import javax.swing.text.MaskFormatter;

import org.apache.commons.compress.compressors.brotli.BrotliCompressorInputStream;
import org.apache.xmlbeans.impl.xb.xsdschema.Public;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.erp.qa.util.TestUtil;

public class TestBase {
	public static WebDriver driver;
	 public static Properties prop;		
	
	public TestBase()
	{
		try {
			prop =new Properties();
			FileInputStream fis= new FileInputStream("C:\\Users\\HOPRIYANKASURVE\\eclipse-workspace\\ERP_HybridFramework\\src\\main\\java\\com\\erp\\qa\\config\\config.properties");
			prop.load(fis);
			
		}
		catch (FileNotFoundException e) {
			e.printStackTrace();
			
		}
		catch (IOException e) {
			e.printStackTrace();
		}
	}			
		 public  static void initialization()
		{
			String browserName= prop.getProperty("browser");
			
			if(browserName.equals("edge"))
			{
				driver=new EdgeDriver();				
			}
			else if (browserName.equals("chrome")) {
				driver=new ChromeDriver();	
			}					
			driver.manage().window().maximize();		
			driver.get(prop.getProperty("url"));			
		}
		// @AfterMethod
		 public void teardown()
		 {
			 driver.quit();
		 }

}
