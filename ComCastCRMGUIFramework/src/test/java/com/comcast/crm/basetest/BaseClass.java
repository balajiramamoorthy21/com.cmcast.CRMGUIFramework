package com.comcast.crm.basetest;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.comcast.crm.generic.databaseUtility.DataBaseUtility;
import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.generic.webdriverutility.WebDriverUtility;
import com.comcast.crm.objectrepositoryutility.LoginPage;

public class BaseClass {
	DataBaseUtility dbLib= new DataBaseUtility();
	FileUtility fLib=new FileUtility();
	ExcelUtility eLib= new ExcelUtility();
	JavaUtility jLib= new JavaUtility();
	WebDriverUtility wLib= new WebDriverUtility();
	public WebDriver driver=null;

	
	@BeforeSuite
	public void configBs() {
		System.out.println("connect db");
		
	}
	@BeforeClass
	public void configBC() throws Throwable {
		System.out.println("====Execute bC====");
		String BROWSER = fLib.getDataFromPropertiesFile("browser");
		
		if(BROWSER.equals("chrome")) {
			driver=new ChromeDriver();
		}
		else if(BROWSER.equals("firefox")) {
			driver=new FirefoxDriver();
		}
		else if(BROWSER.equals("edge")) {
			driver=new EdgeDriver();
		}else {
			driver = new EdgeDriver();
		}
		
		wLib.waitForPageToLoad(driver);


	}
	@AfterClass
	public void configAC() {
		System.out.println("====Execute AC====");	
		driver.quit();
	}
	@AfterSuite
	public void configAS() {
		System.out.println("====Execute AS====");
	}
	@AfterMethod
	public void configAM() {
		System.out.println("====Execute AM====");
	}
	@BeforeMethod
	public void configBM() throws Throwable {
		System.out.println("====Execute BM====");
		LoginPage lp=new LoginPage(driver);
		String URL = fLib.getDataFromPropertiesFile("url");
		String USERNAME = fLib.getDataFromPropertiesFile("username");
		String PASSWORD = fLib.getDataFromPropertiesFile("password");
		lp.loginToApp(URL,USERNAME , PASSWORD);	
	}

}
