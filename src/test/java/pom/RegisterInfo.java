package pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.BaseClass;

public class RegisterInfo extends BaseClass{
WebDriver driver;
	public RegisterInfo(WebDriver driver) {
		this.driver= driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//b[text()='Enter Account Information']")
	private WebElement inforText;
	
	
	public String verifyinfoText() {
		return verifyText(inforText);
	}
}
