package Pages;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

public class CheckOut {
	
	public WebDriver driver;
	
	@FindBy(xpath = "//input[@value='Continue' and @onclick='Billing.save()']")WebElement cont;
	@FindBy(id = "PickUpInStore") WebElement cbox;
	@FindBy(xpath = "//input[@onclick='Shipping.save()']") WebElement contin;
	@FindBy(xpath = "//input[@onclick='PaymentMethod.save()']")WebElement Paymnt;
	@FindBy(xpath = "//input[@onclick='PaymentInfo.save()']") WebElement payInfo;
	@FindBy(xpath = "//input[@onclick='ConfirmOrder.save()']")WebElement confirm;
	
	@FindBy(xpath = "//input[@value='Continue']")WebElement ok;
	
	
	public CheckOut(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void Billing() {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(cont));
		cont.click();
	}
	public void Pickup() {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(cbox));
		cbox.click();
	}
	public void Shipping() {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(contin));
		contin.click();
	}
	public void Payment() {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(Paymnt));
		Paymnt.click();
	}
	public void PayInfo(){
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(payInfo));
		payInfo.click();
	}

	public void Confirm() {
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView();", confirm);
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(confirm));
		confirm.click();
	}
	
	public void finalConfirm(){
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(ok));
		SoftAssert s=new SoftAssert();
		boolean g=ok.isEnabled();
		s.assertTrue(g);
		s.assertAll();
		ok.click();
	}
}
