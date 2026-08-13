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

public class CreateOrganizationWithPhonenumerTest {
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
    			 String orgName = eLib.getDataFromExcel("sheet1", 7, 2)+jLib.getRandomNumber();
    			 String phoneNumber= eLib.getDataFromExcel("sheet1", 1, 3);
    		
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
        
        driver.findElement(By.linkText("Organizations")).click();
        
        driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
        driver.findElement(By.name("accountname")).sendKeys(orgName);
        driver.findElement(By.xpath("//input[@id='phone']")).sendKeys(phoneNumber);
        driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
    
        
        
      //verify header Phone number info expected result
        String actPhoneNumber = driver.findElement(By.xpath("//span[@id='dtlview_Phone']")).getText();
        if(actPhoneNumber.equals(phoneNumber)) {
        	System.out.println(phoneNumber +"is created==PASS");
        }else {
        	System.out.println(phoneNumber +"is not created==FAIL");

        }
              
        driver.quit();
	}

}
