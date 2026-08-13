package pac1;

import org.testng.annotations.Test;

import com.comcast.crm.basetest.BaseClass;
import com.comcast.crm.objectrepositoryutility.LoginPage;

public class SerachContactTest extends BaseClass {
	@Test
	public void serachContactTest() {
		/*
		 * step1: login to app
		 */
		LoginPage lp= new LoginPage(driver);
		lp.loginToApp("url","username" , "password");
		
	}
	

}
