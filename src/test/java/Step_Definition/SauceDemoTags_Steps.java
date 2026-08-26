package Step_Definition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SauceDemoTags_Steps {
	@Given("user is on SauceDemoApp login page")
	public void user_is_on_sauce_demo_app_login_page() {
	    System.out.println("User is SauceDemoApp login page");
	}

	@When("user enters valid username")
	public void user_enters_valid_username() {
	    System.out.println("user has entered valid username");
	}

	@When("user enters valid password")
	public void user_enters_valid_password() {
		System.out.println("user has entered valid password");
	}

	@When("user clicks on Login button")
	public void user_clicks_on_login_button() {
		System.out.println("user has clicked on Login button");
	}

	@Then("user should be navigated to Product page")
	public void user_should_be_navigated_to_product_page() {
		System.out.println("user is navigated to Product page");
	}

	@Given("user is logged in to SauceDemo")
	public void user_is_logged_in_to_sauce_demo() {
		System.out.println("user has logged in");
	}

	@Then("Products page should be displayed")
	public void products_page_should_be_displayed() {
		System.out.println("Products page is displayed");
	}

	@Then("Sauce Labs Backpack should be displayed")
	public void sauce_labs_backpack_should_be_displayed() {
		System.out.println("Sauce Labs Backpack is displayed");
	}

	@When("user adds Sauce Labs Backpack to the cart")
	public void user_adds_sauce_labs_backpack_to_the_cart() {
		System.out.println("user has added Sauce Labs Backpack into the cart");
	}

	@Then("cart should display one product")
	public void cart_should_display_one_product() {
		System.out.println("Product is in the cart");
	}

	@When("user proceeds to checkout of SauceDemo App")
	public void user_proceeds_to_checkout_of_sauce_demo_app() {
		System.out.println("user is on checkout page of SauceDemo App");
	}

	@When("user enters customer information into form")
	public void user_enters_customer_information_into_form() {
		System.out.println("user has entered customer information");
	}

	@When("user clicks on Continue button")
	public void user_clicks_on_continue_button() {
		System.out.println("Clicked on Continue Button");
	}

	@When("user clicks on Finish button")
	public void user_clicks_on_finish_button() {
		System.out.println("Clicked on Finish Button");
	}

	@Then("order confirmation message should be displayed")
	public void order_confirmation_message_should_be_displayed() {
		System.out.println("Order confirmed message is displayed");
	}

	@When("user enters invalid username")
	public void user_enters_invalid_username() {
		System.out.println("user has entered invalid username");
	}

	@When("user enters invalid password")
	public void user_enters_invalid_password() {
		System.out.println("user has entered invalid password");
	}

	@Then("login error message should be displayed")
	public void login_error_message_should_be_displayed() {
		System.out.println("Error message is displayed on login page");
	}

}








