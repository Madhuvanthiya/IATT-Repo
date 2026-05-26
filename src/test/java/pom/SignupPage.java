package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.BaseClass;

public class SignupPage extends BaseClass{
	WebDriver driver;
	public SignupPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//h2[text()='New User Signup!']")
	private WebElement newUserText;
	
	@FindBy(xpath = "//input[@placeholder='Name']")
	private WebElement name;
	
	@FindBy(xpath = "//input[@data-qa='signup-email']")
	private WebElement email;
	
	@FindBy(xpath = "//button[@data-qa='signup-button']")
	private WebElement signUp;
	
	@FindBy(xpath = "//p[text()='Email Address already exist!']")
	private WebElement errormsg;
	
	public String errormessage() {
		return verifyText(errormsg);
	}
	
	public void register() {
		enterButton(signUp);
	}
	
	
	
	public String validateText() {
		return verifyText(newUserText);
	}
	public void registerinfo(String user,String id) {
		enterValue(name, user);
		enterValue(email, id);
	}
	
	
	
	
	
}
