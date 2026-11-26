package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;

public class TC001_AccountRegisterationTest extends BaseClass{


	
	@Test(groups={"Regression","Master"})
	public void verify_account_registration() {
   
		logger.info("Test execution started...");
	HomePage hp=new HomePage(driver);
	
	hp.ClickMyAccount();
	logger.info("***Clicked on My Account");
	hp.ClickRegister();
	logger.info("***Clicked on Register");

	AccountRegistrationPage regpage=new AccountRegistrationPage(driver);
	logger.info("***Providing user details");

	regpage.setFirstName(randomeString().toUpperCase());
	regpage.setLastName(randomeString().toUpperCase());
	regpage.setEmail(randomeString()+"@gmail.com");  // randomly generated the email
	regpage.setTelephone(randomeNumber());
	// regpage.setPassword(randomeAlphaNumberic());
	// regpage.setConfirmPassword(randomeAlphaNumberic());

	
	String password=randomeAlphaNumberic();
	regpage.setPassword(password);
	regpage.setConfirmPassword(password); 
	regpage.chkPolicy();
	regpage.ClickContinue();
	
	String msgConfirmation=regpage.getConfirmationMsg();
	Assert.assertEquals(msgConfirmation, "Your Account Has Been Created!");
		
	}
	
	
}
