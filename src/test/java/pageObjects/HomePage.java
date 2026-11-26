package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

	WebDriver driver;
	
	
	// constructor
	public HomePage(WebDriver driver) {
		super(driver);
	}
	
	// locators
	@FindBy(xpath="//a[@title='My Account']")
	WebElement lnkMyaccount;
	
	@FindBy(xpath="//ul[@class='dropdown-menu dropdown-menu-right']//a[normalize-space()='Register']")
	WebElement lnkRegister;
	
	@FindBy(linkText="Login")
	WebElement linklogin;
	// Methods
	public void ClickMyAccount() {
		lnkMyaccount.click();
		
	}
	
	public void ClickRegister() {
		lnkRegister.click();
	}
	
	public void clickklogin() {
		linklogin.click();
		
	}
	
}

