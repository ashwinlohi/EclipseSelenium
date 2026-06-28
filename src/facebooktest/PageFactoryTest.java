package facebooktest;

import java.time.Duration;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

//port facebookfile.ForgotpsPageFactry;
import facebookfile.PageFactoryDetails;


public class PageFactoryTest {
	WebDriver driver;
	@BeforeTest
	public void envSetup() {
		driver = new ChromeDriver();
		
	}
	@BeforeMethod
	public void urlInsertion() {
		driver.get("https://mail.rediff.com/cgi-bin/login.cgi/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}
	@Test
	public void inputPssing() throws InterruptedException {
		PageFactoryDetails fb=new PageFactoryDetails(driver);
		fb.valueEnter("ashwin","asw21357");
		fb.bottnclk();
		Thread.sleep(1000);
		

}
	/*
	@Test(dependsOnMethods="inputPssing")
	public void forgtpasswrd() throws InterruptedException {
		ForgotpsPageFactry fr=new ForgotpsPageFactry (driver);
		fr.frgtClk();
		Thread.sleep(1000);
		ForgotpsPageFactry fc=new ForgotpsPageFactry(driver);
		fr.frgtPas("asd@gamil.com");
		fc.contnclk();
		Thread.sleep(1000);
		*/
	//
	@AfterTest
	public void clsBrwsr() {
		driver.quit();
	}
}
