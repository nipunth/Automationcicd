package nipunproject.SeleniumFrameworkDesign;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import TestComponents.BaseTests;

public class SubmitOrderTest extends BaseTests {

	@Test(dataProvider = "getData", retryAnalyzer=TestComponents.RetryListeners.class)
	public void submitOrder(HashMap<String, String> input) throws InterruptedException, IOException {

		String productName = "ZARA COAT 3";
		String country = "india";
		ProductCatalogue productCatalogue = lp.loginApplication(input.get("email"), input.get("password"));
		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(productName);
		CartPage cartPage = productCatalogue.goToCartPage();
		Boolean match = cartPage.verifyProdDisplay(productName);
		Assert.assertTrue(match);
		CheckOutPage checkOutPage = cartPage.goToCheckOut();
		checkOutPage.selectCountry(country);
		String confirmmssg = checkOutPage.placeOrder();
		Assert.assertTrue(confirmmssg.equalsIgnoreCase("Thankyou for the order."));
	}

	@Test(dependsOnMethods = { "submitOrder" },retryAnalyzer=TestComponents.RetryListeners.class)
	public void orderHistoryTest() {
		ProductCatalogue productCatalogue = lp.loginApplication("thakurnipun9@gmail.com", "Nipun@123");
		OrderPage orderPage = productCatalogue.goToOrdersPage();
		Boolean match = orderPage.verifyOrderDisplay("ZARA COAT 3");
		Assert.assertTrue(match);
	}

	

	@DataProvider
	public Object[][] getData() throws IOException {

		List<HashMap<String, String>> data = getJsonDataToMap(
				System.getProperty("user.dir") + "\\src\\test\\java\\Data\\LoginData.json");
		return new Object[][] { { data.get(0) }, { data.get(1) } };
	}

}
