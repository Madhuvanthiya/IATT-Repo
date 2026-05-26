package stepdef;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;

import base.BaseClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pom.HomePage;
import pom.SignupPage;

public class ExistEmail extends BaseClass{
HomePage hp;
SignupPage sp;

@Given("user Launch browser and Navigate to url {string}")
public void user_launch_browser_and_navigate_to_url(String string) {
	launchBrowser(string);
	hp= new HomePage(driver);
	sp= new SignupPage(driver);
	
}

@Then("user verify that home page is visible successfully")
public void user_verify_that_home_page_is_visible_successfully() {
	String hometitle = driver.getTitle();
	//System.out.println(hometitle);
	Assert.assertEquals("Home Page visible successfully", "Automation Exercise", hometitle);
}

@When("user click on Signup \\/ Login button")
public void user_click_on_signup_login_button() {
	hp.signUpclick();
}

@Then("user Verify {string} is visible")
public void user_verify_is_visible(String string) {
	Assert.assertEquals("text visible", string, sp.validateText());
}

@When("user enter name and already registered email address")
public void user_enter_name_and_already_registered_email_address() {
	sp.registerinfo("madhu", "madhu123@gmail.com");
}

@When("user click Signup button")
public void user_click_signup_button() {
sp.register();
}

@Then("user verify error {string} is visible")
public void user_verify_error_is_visible(String string) {
	Assert.assertEquals("Exist email ID: ", string, sp.errormessage());
}

}
