package StepDefinitions;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import TestComponents.BaseTests;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import nipunproject.SeleniumFrameworkDesign.CartPage;
import nipunproject.SeleniumFrameworkDesign.CheckOutPage;
import nipunproject.SeleniumFrameworkDesign.LandingPage;
import nipunproject.SeleniumFrameworkDesign.ProductCatalogue;

public class StepDefinitionImpl extends BaseTests {
	
	public LandingPage lp;
	public ProductCatalogue productCatalogue;
	@Given("I landed on Ecommerce Page")
	public void I_landed_on_Ecommerce_Page() throws IOException {
		lp=launchApplication();
	}
	
	@Given("Login with {string} and {string}")
	public void login_with_username_and_password(String username, String password) {
	productCatalogue=lp.loginApplication(username,password);
	}
	
	@When("I add {string} to cart")
	public void I_add_product_to_cart(String productname) {
		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(productname);
	}
	
	@And("Checkout {string} and submit the order")
	public void checkout_submit_order(String productname) {
		CartPage cartPage = productCatalogue.goToCartPage();
		Boolean match = cartPage.verifyProdDisplay(productname);
		Assert.assertTrue(match);
		CheckOutPage checkOutPage = cartPage.goToCheckOut();
		checkOutPage.selectCountry("india");
		String confirmmssg = checkOutPage.placeOrder();
		Assert.assertTrue(confirmmssg.equalsIgnoreCase("Thankyou for the order."));
		
	}
	@Then("verify message is displayed on ConfirmationPage")
	public void verify_message() {
		driver.close();		
	}
	

}
