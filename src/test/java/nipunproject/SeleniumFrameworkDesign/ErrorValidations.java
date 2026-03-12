package nipunproject.SeleniumFrameworkDesign;

import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import TestComponents.BaseTests;

public class ErrorValidations extends BaseTests{
	
	@Test(retryAnalyzer=TestComponents.RetryListeners.class)
	public void LoginErrorValidation() throws InterruptedException, IOException {
		
		String productName = "ZARA COAT 3";
		lp.loginApplication("thakurnipun9@gmail.com", "Nipun@1234");	
		Assert.assertEquals("Incorrect email or password.", lp.getErrorMessage());	
	}
	
	@Test(retryAnalyzer=TestComponents.RetryListeners.class)
	public void productErrorValidation() throws InterruptedException, IOException {
		
		String productName = "ZARA COAT 3";
		String country="india";
		ProductCatalogue productCatalogue=lp.loginApplication("thakurnipun9@gmail.com", "Nipun@123");	
		List<WebElement> products=productCatalogue.getProductList();
		productCatalogue.addProductToCart(productName);
		CartPage cartPage=productCatalogue.goToCartPage();
		Boolean match=cartPage.verifyProdDisplay(productName);
		Assert.assertTrue(match);		
	}

}
