package orangeSD;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import orangeHRMpages.Supportpage;

public class Supportdash extends Baseclass {
	
	private Supportpage sp;
	
	
//	@When("I close any popup if present")
//	public void i_close_any_popup_if_present() {
//	    // Write code here that turns the phrase above into concrete actions
//	    throw new io.cucumber.java.PendingException();
//	}

	@When("I click the profile dropdown")
	public void i_click_the_profile_dropdown() {
		sp= new Supportpage(driver);
		sp.dropsu();
	}

	@And("I click on Support link")
	public void i_click_on_support_link() {
		sp.sppt();
	}

	@Then("I should see text {string}")
	public void i_should_see_text(String string) {
		Assert.assertEquals(driver.findElement(By.xpath("//h6[normalize-space()='Getting Started with OrangeHRM']")).isDisplayed(), true);
	}
}
