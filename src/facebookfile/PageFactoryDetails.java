package facebookfile;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PageFactoryDetails {
	WebDriver driver;
	@FindBy(name="login")
	WebElement username;
	@FindBy(name="passwd")
	WebElement passwrd;
	@FindBy(xpath="//button[normalize-space()='Log In']")
	WebElement sub;
	
	public PageFactoryDetails(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements( driver,this);
		
	}
	
public void valueEnter(String un,String ps) {
	username.sendKeys(un);
	passwrd.sendKeys(ps);
	
	
}
public void bottnclk() {
	sub.click();
	
	
}
	
}


