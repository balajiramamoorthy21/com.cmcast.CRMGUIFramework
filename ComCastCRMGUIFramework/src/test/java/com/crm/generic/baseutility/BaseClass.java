package com.crm.generic.baseutility;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

public class BaseClass {
	@BeforeSuite
	public void configBs() {
		System.out.println("====Execute Bs====");
	}
	@BeforeClass
	public void configBC() {
		System.out.println("====Execute bC====");
	}
	@AfterClass
	public void configAC() {
		System.out.println("====Execute AC====");	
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
	public void configBM() {
		System.out.println("====Execute BM====");
	}
	
	
	

}
