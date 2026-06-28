package facebookfile;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ForgotpsPageFactry {
	WebDriver driver; 
	@FindBy(xpath="//div[@class='x1ja2u2z x78zum5 x2lah0s x1n2onr6 xl56j7k x6s0dn4 xozqiw3 x1q0g3np x972fbf x10w94by x1qhh985 x14e42zd x9f619 xjbqb8w xqbgfmv xbe3n85 x7a1id4 x1d9i5bo x1xila8y x1bumbmr xc8cyl1']")
	WebElement btn;
	@FindBy(id="_r_2_")
	WebElement frgtusr;
	@FindBy(xpath="//div[@class='x1ja2u2z x78zum5 x2lah0s x1n2onr6 xl56j7k x6s0dn4 xozqiw3 x1q0g3np x972fbf x10w94by x1qhh985 x14e42zd x9f619 xtvsq51 xqbgfmv xbe3n85 x7a1id4 x1d9i5bo x1xila8y x1bumbmr xc8cyl1']")
	WebElement contn;
	public ForgotpsPageFactry(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements( driver,this);
	}
	public void frgtClk() {
		btn.click();
	}
		public void frgtPas(String frps) {
			frgtusr.sendKeys(frps);
		}
		public void contnclk() {
			contn.click();
			
			
		}
		
}
System.out.println("Hello");


