package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;

public class TC002_LoginTest extends BaseClass {

	@Test(groups={"Sanity","Master"})
	public void verify_login() {
		logger.info("Login Test Started....");
		
		try {
		// HomePage
		HomePage hp=new HomePage(driver);
		hp.ClickMyAccount();
		hp.clickklogin();
		
		
		// Login Page
		LoginPage lp=new LoginPage(driver);
		lp.setEmail(p.getProperty("email"));
		lp.setPassword(p.getProperty("password"));
		lp.clickLogin();
		
		// MyAccount
		
		MyAccountPage mcc=new MyAccountPage(driver);
		boolean targetPage=mcc.isMyAccountPageExists();
		Assert.assertTrue(targetPage);
		}
		catch(Exception e) {
			Assert.fail();
		}
		logger.info("Login Test Finished....");
	}
	
	
	
}
