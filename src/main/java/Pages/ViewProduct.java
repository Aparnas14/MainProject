package Pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;


public class ViewProduct {
	
	public WebDriver driver;
	
	@FindBy(xpath = "//a[@href='/electronics'][1]") WebElement ele;
	@FindBy(xpath = "//a[@href='/cell-phones'][1]") WebElement cel;
	@FindBy(xpath = "//input[contains(@onclick,'catalog/43')]") WebElement p1;
	//@FindBy(xpath = "//input[contains(@onclick,'catalog/80')]") WebElement p2;
	
	
	
	public ViewProduct(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void Electronic() {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOf(ele));
		Actions act=new Actions(driver);
		act.moveToElement(ele);
		act.build().perform();
		
	}
	public void cell() {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.elementToBeClickable(cel));
		cel.click();
	}

	public void product1() {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(p1));
		SoftAssert s=new SoftAssert();
		boolean c=p1.isEnabled();
		s.assertTrue(c);
		s.assertAll();
		p1.click();
	}
	
}
