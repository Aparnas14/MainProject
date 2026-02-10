package Pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MyAccount {
	
	public WebDriver driver;
	
	@FindBy(partialLinkText = "@gmail.com") WebElement acct;
	@FindBy(xpath = "//a[text()='Addresses'][1]") WebElement adrz;
	@FindBy(xpath = "//input[@value='Add new']") WebElement add;
	@FindBy(id = "Address_FirstName") WebElement fname;
	@FindBy(id = "Address_LastName") WebElement lname;
	@FindBy(id = "Address_Email") WebElement mail;
	@FindBy(id = "Address_Company") WebElement com;
	@FindBy(id = "Address_CountryId") WebElement ctry;
	@FindBy(id = "Address_StateProvinceId") WebElement st;
	@FindBy(id = "Address_City")WebElement ct;
	@FindBy(id = "Address_Address1") WebElement add1;
	@FindBy(id="Address_Address2") WebElement add2;
	@FindBy(id = "Address_ZipPostalCode")WebElement zip;
	@FindBy(id = "Address_PhoneNumber") WebElement phn;
	@FindBy(id = "Address_FaxNumber") WebElement fx;
	@FindBy(xpath = "//input[@value='Save']") WebElement ok;
	
	public MyAccount(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void account() {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(acct));
		acct.click();
	}
	public void address() {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(adrz));
		adrz.click();
	}

	public void addNew() {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(add));
		add.click();
	}
	
	public void firstname(String n) {
		fname.sendKeys(n);
		
	}
	public void lastname(String n) {
		lname.sendKeys(n);
		
	}
	public void email(String e) {
		mail.sendKeys(e);
		
	}
	public void company(String c) {
		com.sendKeys(c);
		
	}
	public void country(String c) {
		Select s=new Select(ctry);
		//WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
		//wait.until(ExpectedConditions.elementToBeSelected(ctry));
		s.selectByVisibleText(c);
		
	}
	public void state(String s) {
		Select p=new Select(st);
		//WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(30));
		//wait.until(ExpectedConditions.elementToBeSelected(st));
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(ctry));
		p.selectByVisibleText(s);;
		
	}
	public void city(String c) {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(40));
		wait.until(ExpectedConditions.visibilityOf(ct));
		ct.sendKeys(c);
		
	}
	public void address1(String a) {
		add1.sendKeys(a);
		
	}
	public void address2(String a) {
		add2.sendKeys(a);
		
	}
	public void postalcode(String p) {
		zip.sendKeys(p);
	}
	public void phone(String na) {
		phn.sendKeys(na);
		
	}
	public void fax(String f) {
		fx.sendKeys(f);
		
	}
	public void save() {
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.elementToBeClickable(ok));
		ok.click();
	}
	
}
