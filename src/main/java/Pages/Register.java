package Pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

public class Register {

	public WebDriver driver;
	
	@FindBy(xpath = "//a[text()='Register']") WebElement regt;
	@FindBy(id = "gender-female") WebElement f;
	@FindBy(id = "FirstName") WebElement fname;
	@FindBy(id="LastName")WebElement lname;
	@FindBy(id = "Email") WebElement email;
	@FindBy(id = "Password")WebElement pass;
	@FindBy(id = "ConfirmPassword")WebElement cpass;
	@FindBy(id = "register-button") WebElement button;
	@FindBy(xpath = "//input[@value='Continue']") WebElement cont;
	
	public Register(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void Regt() {
		
		regt.click();
	}
	public void female() {
	 	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.elementToBeClickable(f));
		f.click();
		SoftAssert s=new SoftAssert();
		boolean b=f.isSelected();
		s.assertTrue(b);
		s.assertAll();
	}
	
	public void firstName(String n) {
		fname.sendKeys(n);
	}
	public void lastName(String l) {
		lname.sendKeys(l);
	}
	public void email(String e) {
		email.sendKeys(e);
	}
	public void password(String p) {
		pass.sendKeys(p);
	}
	public void conpassword(String c) {
		cpass.sendKeys(c);
	}
	
	
	public void submit() {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.elementToBeClickable(button));
		button.click();
	}
	public void conti() {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.elementToBeClickable(cont));
		cont.click();
		
	}
	
}
