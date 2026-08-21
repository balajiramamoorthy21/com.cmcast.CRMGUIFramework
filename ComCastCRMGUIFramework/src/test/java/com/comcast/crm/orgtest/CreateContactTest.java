package com.comcast.crm.orgtest;
import java.util.Random;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.comcast.crm.generic.fileutility.ExcelUtility;
import com.comcast.crm.generic.fileutility.FileUtility;
import com.comcast.crm.generic.webdriverutility.JavaUtility;
import com.comcast.crm.generic.webdriverutility.WebDriverUtility;

public class CreateContactTest {

	public static void main(String[] args) throws Throwable {
		/*create object*/
		FileUtility fLib=new FileUtility();
		ExcelUtility eLib= new ExcelUtility();
		JavaUtility jLib= new JavaUtility();
		WebDriverUtility wLib= new WebDriverUtility();

	
		String BROWSER =fLib.getDataFromPropertiesFile("browser");
		String USERNAME = fLib.getDataFromPropertiesFile("username");
		String PASSWORD = fLib.getDataFromPropertiesFile("password");
		String URL = fLib.getDataFromPropertiesFile("url");
    			
    			// generate random number
    			 Random random= new Random();
    			 int randomInt = random.nextInt(1000);			
    			//read testscript data from excel
    			 String lastName= eLib.getDataFromExcel("sheet2", 1, 2)+jLib.getRandomNumber();
    			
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
        
        driver.findElement(By.name("user_name")).sendKeys(USERNAME);
        driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
        driver.findElement(By.id("submitButton")).click();
        
        driver.findElement(By.linkText("Contacts")).click();
        
        driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
        
        
        driver.findElement(By.name("lastname")).sendKeys(lastName);
        driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
     
        
        
      //verify header Phone number info expected result
        String actLastName = driver.findElement(By.xpath("//span[@id='dtlview_Last Name']")).getText();
        if(actLastName.equals(lastName)) {
        	System.out.println(lastName +"is created==PASS");
        }else {
        	System.out.println(lastName +"is not created==FAIL");

        }
 
        driver.quit();
	}



}
