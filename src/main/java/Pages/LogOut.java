package Pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

public class LogOut {
	
	public WebDriver driver;
	
	@FindBy(xpath = "//a[text()='Log out']") WebElement out;
	
	public LogOut(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	public void out() {
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(out));
		SoftAssert s=new SoftAssert();
		boolean b=out.isEnabled();
		s.assertTrue(b);
		s.assertAll();
		out.click();
	}

}
