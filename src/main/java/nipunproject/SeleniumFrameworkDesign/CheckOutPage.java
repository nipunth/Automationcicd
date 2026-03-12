package nipunproject.SeleniumFrameworkDesign;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import AbstractComponent.AbstractComponent;

public class CheckOutPage extends AbstractComponent{
	
	WebDriver driver;
	
	public CheckOutPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(css="[placeholder='Select Country']")
	WebElement selectCountry;
	
	@FindBy(xpath="(//button[contains(@class,'ta-item')])[2]")
	WebElement countrySearchOptions;
	
	@FindBy(css=".action__submit")
	WebElement placeOrder;
	
	@FindBy(css=".hero-primary")
	WebElement confirmMessage;
	
	By countryListBlock=By.cssSelector(".ta-results");
	By country=By.cssSelector("[placeholder='Select Country']");
	By mssg=By.cssSelector(".hero-primary");
	
	

	public void selectCountry(String countryToBeSelected) {	
		elementToClickable(country);
		Actions a=new Actions(driver);
		a.sendKeys(selectCountry,countryToBeSelected).build().perform();
		waitForElementToAppear(countryListBlock);		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].click();", countrySearchOptions);		
	}
	
	public String placeOrder() {
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", placeOrder);
		waitForElementToAppear(mssg);
		String confirmmssg = confirmMessage.getText();
		return confirmmssg;
		
		
		
	}
	
}
