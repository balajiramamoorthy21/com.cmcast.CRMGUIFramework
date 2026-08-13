package com.comcast.crm.orgtest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.generic.webdriverutility.WebDriverUtility;

public class CreateorganizationWithIndustriesTest {
	public static void main(String[] args) throws Throwable {
		FileUtility fLib=new FileUtility();
		JavaUtility jLib= new JavaUtility();
		ExcelUtility eLib= new ExcelUtility();
		WebDriverUtility wLib= new WebDriverUtility();

	
		String BROWSER =fLib.getDataFromPropertiesFile("browser");
		String USERNAME = fLib.getDataFromPropertiesFile("username");
		String PASSWORD = fLib.getDataFromPropertiesFile("password");
		String URL = fLib.getDataFromPropertiesFile("url");
    			
    				
    			//read testscript data from excel
    			 String orgName = eLib.getDataFromExcel("sheet1", 1, 2);
    			 String lastName= eLib.getDataFromExcel("sheet1", 1, 2)+jLib.getRandomNumber();
    			 String induestry=eLib.getDataFromExcel("sheet1", 1, 3);
    			 String type = eLib.getDataFromExcel("sheet1", 1, 4);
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
    			
    	//login		
    			wLib.waitForPageToLoad(driver);
        driver.get(URL);    
        driver.findElement(By.name("user_name")).sendKeys(USERNAME);
        driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
        driver.findElement(By.id("submitButton")).click();
        //navigate
        driver.findElement(By.linkText("Organizations")).click();
        
        driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
        driver.findElement(By.name("accountname")).sendKeys(orgName);
        WebElement industrydrop = driver.findElement(By.xpath("//select[@name='industry']"));
        Select s=new Select(industrydrop);
        s.selectByVisibleText(induestry);
        
        WebElement typedrop = driver.findElement(By.xpath("//select[@name='accounttype']"));
        Select s1=new Select(typedrop);
        s1.selectByVisibleText(type);
        
        driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
        
    
      //verify the industries and type
        String actIndustries = driver.findElement(By.xpath("//span[@id='dtlview_Industry']")).getText();
        if(actIndustries.equals(induestry)) {
        	System.out.println(induestry +" infromation is verified==PASS");
        }else {
        	System.out.println(orgName +"infromation is not verified==FAIL");

        }
        
        String actType = driver.findElement(By.xpath("//span[@id='dtlview_Type']")).getText();
        if(actType.equals(type)) {
        	System.out.println(type +" infromation is verified==PASS");
        }else {
        	System.out.println(type +"infromation is not verified==FAIL");

        }
           
        driver.quit();
	}

}
