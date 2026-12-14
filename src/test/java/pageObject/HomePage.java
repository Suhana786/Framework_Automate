package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends Basepage {
	
	public HomePage(WebDriver driver) {
		
		super(driver);
	}
	
	//locators
	
	@FindBy(xpath="//span[normalize-space()='My Account']") WebElement linkmyaccount;
	@FindBy(xpath="//a[normalize-space()='Register']") WebElement linkRegister;


	@FindBy(xpath="//a[normalize-space()='Login']") WebElement linkLogin;
	//actions
	
	public void clickmyaccount() {
		
		
		linkmyaccount.click();
	}
	
	public void clickregister() {
		
		
		linkRegister.click();
	}
	
	public void clickLogin() {
		
		linkLogin.click();
	}

}
