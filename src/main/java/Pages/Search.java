package Pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

public class Search {

	public WebDriver driver;
	
	@FindBy(id = "small-searchterms") WebElement sbox;
	@FindBy(xpath = "//input[@value='Search store']//following::input[1]") WebElement ok;
	
	public Search(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	public void searchBox(String s) {
		sbox.sendKeys(s);
	}
	public void srch() {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(ok));
		SoftAssert s=new SoftAssert();
		boolean v=ok.isEnabled();
		s.assertTrue(v);
		s.assertAll();
		ok.click();
}
}
