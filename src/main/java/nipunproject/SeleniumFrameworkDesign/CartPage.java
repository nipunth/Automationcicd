package nipunproject.SeleniumFrameworkDesign;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

import AbstractComponent.AbstractComponent;

public class CartPage extends AbstractComponent {

	WebDriver driver;

	public CartPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
	}

	@FindBy(css = ".cartSection h3")
	List<WebElement> prodTitles;

	@FindBy(css = ".totalRow button")
	WebElement checkOut;
	
	By cartPageLoad=By.cssSelector(".cartSection h3");

	public boolean verifyProdDisplay(String productName) {
		// List<WebElement> prodCart = driver.findElements(By.cssSelector(".cartSection
		// h3"));
		numberOfElementWait(cartPageLoad);
		Boolean match = prodTitles.stream().anyMatch(cp -> cp.getText().equalsIgnoreCase(productName));
		return match;
	}

	public CheckOutPage goToCheckOut() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", checkOut);
		CheckOutPage checkOutPage=new CheckOutPage(driver);	
		return checkOutPage;

	}

}
