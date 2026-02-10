package Pages;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ShoppingCart {

	public WebDriver driver;
	
	@FindBy(xpath = "//span[text()='Shopping cart']") WebElement sCart;
	@FindBy(xpath = "//input[contains(@onclick,'setLocation')]") WebElement go;
	@FindBy(id = "CountryId") WebElement ctry;
	@FindBy(id="StateProvinceId") WebElement st;
	@FindBy(id = "ZipPostalCode") WebElement zip;
	@FindBy(name = "estimateshipping")WebElement estimate;
	@FindBy(name = "termsofservice") WebElement term;
	@FindBy(id = "checkout")WebElement out;
	
	public ShoppingCart(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void cart() {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(40));
		wait.until(ExpectedConditions.visibilityOf(sCart));
		sCart.click();
		//Actions act=new Actions(driver);
		//act.moveToElement(sCart);
		//act.build().perform();
		
	}
	/*
	public void goToCart() {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(go));
		go.click();
	}
	*/
	public void country(String c) {

		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(ctry));
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView();", ctry);
		
		Select s=new Select(ctry);
		s.selectByVisibleText(c);
	}
	public void state(String s) {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOf(st));
		Select ss=new Select(st);
		ss.selectByVisibleText(s);
	}
	public void zipCode(String z) {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(zip));
		zip.sendKeys(z);
	}
	public void estimateShipping() {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(estimate));
		estimate.click();
	}
	public void TandC(){
		term.click();
		
	}
	public void checkOut() {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(out));
		out.click();
		
	}
	
}
