package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.BaseClass;

public class HomePage extends BaseClass{
WebDriver driver;
	public HomePage(WebDriver driver) {
		this.driver= driver;
		PageFactory.initElements(driver, this); 
	}
	
	@FindBy(xpath = "//a[text()=' Signup / Login']") 
	private WebElement signupButton;
	
	public void signUpclick() {
		enterButton(signupButton);
	}
	
	
	
}
