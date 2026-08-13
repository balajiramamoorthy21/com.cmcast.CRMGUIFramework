package com.comcast.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationInfoPage {              // Rule 1.
	
	@FindBy(name="user_name")					//Rule 2.
	WebElement usernameEdt;
	
	@FindBy(name="user_password")
	WebElement passwordEdt;
	
	
	@FindBy(id="submitButton")
	WebElement loginBtn;
	
	public OrganizationInfoPage( WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getUsernameEdt() {
		;
		return usernameEdt;
	}

	public WebElement getPasswordEdt() {
		return passwordEdt;
	}

	public WebElement getLoginBtn() {
		return loginBtn;
		
	}
	public void loginToApp(String username,String password) {
		usernameEdt.sendKeys(username);
		passwordEdt.sendKeys(password);
		loginBtn.click();


	}
}
