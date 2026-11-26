package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import utilities.DataProviders;

/*Data is valid  - login success - test pass - logout
Data is valid -- login failed - test fail

Data is invalid - login success - test fail - logout
Data is invalid -- login failed - test pass
*/

public class TC003_LoginDataDrivenTest extends BaseClass {

		
		@Test(dataProvider="LoginData", dataProviderClass=DataProviders.class, groups="Datadriven") // getting data provider from the different class
		public void verify_LoginDataDrivenTest(String email, String pwd, String exp) 
		{	
			logger.info("TC003Login Started");
			try {
			// HomePage
			HomePage hp=new HomePage(driver);
			hp.ClickMyAccount();
			hp.clickklogin();
			
			
			// Login Page
			LoginPage lp=new LoginPage(driver);
			lp.setEmail(email);
			lp.setPassword(pwd);
			lp.clickLogin();
			
			// MyAccount
			
			MyAccountPage mcc=new MyAccountPage(driver);
			boolean targetPage=mcc.isMyAccountPageExists();
	     // 	Assert.assertTrue(targetPage);
			
			
			//  Data is valid  - login success - test pass - logout
			// Data is valid -- login failed - test fail
			
			
			if (exp.equalsIgnoreCase("Valid")) {
    if(targetPage==true)
    {
        mcc.clickLogout();
        Assert.assertTrue(true);
    }
    else {
        Assert.fail("Login failed for valid credentials: " + email);
    }
}



/*
			if (exp.equalsIgnoreCase("Valid")) {
				if(targetPage==true)
				{
				mcc.clickLogout();
				Assert.assertTrue(true);
				}
				else {
					Assert.assertFalse(false);
				}
			}
			
			*/
			
		//	Data is invalid - login success - test fail - logout
		//	Data is invalid -- login failed - test pass
			
			/*
			if (exp.equalsIgnoreCase("Invalid")) {
				if(targetPage==true)
				{
				
				Assert.assertTrue(false);
				}
				else {
				//	mcc.clickLogout();
					Assert.assertFalse(true);
				}	
			}
			
		*/
			
if (exp.equalsIgnoreCase("Invalid")) {
    if (targetPage == true) {
        mcc.clickLogout();
        Assert.fail("Login succeeded with invalid credentials: " + email);
    }
    else {
        Assert.assertTrue(true);
    }
}

			
			
			} catch (Exception e) {
			Assert.fail();	
			}
			logger.info("TC003Login Finished");
	}
	
}




