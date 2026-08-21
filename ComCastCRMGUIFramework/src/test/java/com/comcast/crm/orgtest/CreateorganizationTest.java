package com.comcast.crm.orgtest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.generic.webdriverutility.WebDriverUtility;
import com.comcast.crm.objectrepositoryutility.LoginPage;

public class CreateorganizationTest {
	
	public static void main(String[] args) throws Throwable {
		FileUtility fLib=new FileUtility();
		ExcelUtility eLib= new ExcelUtility();
		JavaUtility jLib= new JavaUtility();
		WebDriverUtility wLib= new WebDriverUtility();
		
		
		String BROWSER =fLib.getDataFromPropertiesFile("browser");
		String USERNAME = fLib.getDataFromPropertiesFile("username");
		String PASSWORD = fLib.getDataFromPropertiesFile("password");
		String URL = fLib.getDataFromPropertiesFile("url");
    			
    			// generate random number
	
    		
    			//read testscript data from excel
    			String orgName = eLib.getDataFromExcel("sheet1", 1, 2)+jLib.getRandomNumber();
    			WebDriver driver=null;
    			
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

        driver.get(URL);
		LoginPage lp= new LoginPage(driver);

		lp.loginToApp(URL,USERNAME, PASSWORD);

        
        driver.findElement(By.linkText("Organizations")).click();
        
        driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
        driver.findElement(By.name("accountname")).sendKeys(orgName);
        driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
        
         //verify header msg  expected result
        String hearInfo = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
        if(hearInfo.contains(orgName)) {
        	System.out.println(orgName +"is created==PASS");
        }else {
        	System.out.println(orgName +"is not created==FAIL");

        }
        
      //verify header orgName info expected result
        String actOrgName = driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText();
        if(actOrgName.equals(orgName)) {
        	System.out.println(orgName +"is created==PASS");
        }else {
        	System.out.println(orgName +"is not created==FAIL");

        }
        
        driver.quit();
	}

}
