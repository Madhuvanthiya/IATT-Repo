package stepdef;

import org.junit.Assert;

import base.BaseClass;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pom.RegisterInfo;
import pom.SignupPage;

public class RegisterUser extends BaseClass {
	
	SignupPage sp;
	RegisterInfo ri;
	
	@When("user enter name as {string} and email address as {string}")
	public void user_enter_name_as_and_email_address_as(String string, String string2) {
		sp= new SignupPage(driver);
		ri= new RegisterInfo(driver);
		sp.registerinfo(string, string2);
	}

	@Then("user verify {string} is visible")
	public void user_verify_is_visible(String string) {
		Assert.assertEquals(string, ri.verifyinfoText());
		
	}

}
