package Pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Login {
	
	public WebDriver driver;
	
	@FindBy(xpath = "//a[text()='Log in']") WebElement log;
	@FindBy(id = "Email") WebElement mail;
	@FindBy(id = "Password") WebElement pass;
	@FindBy(xpath = "//input[@value='Log in']") WebElement ok;
	
	public Login(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void log() {
		log.click();
	}
	public void email(String e) {
		mail.sendKeys(e);
	}
	public void password(String p) {
		pass.sendKeys(p);
	}
	public void submit() {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(ok));
		ok.click();
	}

}
