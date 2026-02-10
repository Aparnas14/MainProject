package test;


import org.openqa.selenium.Alert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;

import com.aventstack.extentreports.Status;

import Base.Base;
import Pages.CheckOut;
import Pages.LogOut;
import Pages.Login;
import Pages.MyAccount;
import Pages.Register;
import Pages.Search;
import Pages.ShoppingCart;
import Pages.ViewProduct;

public class Test extends Base{
	
	@org.testng.annotations.Test(priority=0, enabled=false)
	public void Registration() {
	
		tests=extent.createTest("Registration Page:");
		
		Register r=new Register(driver);
		
		r.Regt();
		r.female();
		r.firstName("Mary");
		r.lastName("Cooper");
		r.email("MaryCooper@gmail.com");
		r.password("@Random123");
		r.conpassword("@Random123");
		r.submit();
		r.conti();
	}
	
	@org.testng.annotations.Test(priority=1)
	public void loginPage() {
		
		tests=extent.createTest("Login page:");
		
		Login l=new Login(driver);
		l.log();
		l.email("MaryCooper@gmail.com");
		l.password("@Random123");
		l.submit();
		
	}
	
	@org.testng.annotations.Test(priority=2, enabled=true)
	public void account() throws InterruptedException {
		tests=extent.createTest("Adding Address:");
		MyAccount a=new MyAccount(driver);
		a.account();
		a.address();
		a.addNew();
		a.firstname("Mary");
		a.lastname("Cooper");
		a.email("MaryCooper@gmail.com");
		a.company("xyz");
		a.country("Canada");
		Thread.sleep(2000);
		a.state("Ontario");
		a.city("Farmley");
		a.address1("House no:23");
		a.address2("Street-2");
		a.postalcode("34098");
		a.phone("1109287554");
		a.fax("007865");
		a.save();
	}
	
	
	@org.testng.annotations.Test(priority=3, enabled=true)
	public void electronics() {
		tests=extent.createTest("Select product:");
		ViewProduct vp=new ViewProduct(driver);
		vp.Electronic();
		vp.cell();
		vp.product1();
	}
	
	@org.testng.annotations.Test(priority=4, enabled=true)
	public void cart() throws InterruptedException {
		tests=extent.createTest("View Cart");
		ShoppingCart sc=new ShoppingCart(driver);
		sc.cart();
		//Alert a=driver.switchTo().alert();
		//a.dismiss();
		//sc.goToCart();
		sc.country("Canada");
		Thread.sleep(2000);
		sc.state("Ontario");
		sc.zipCode("34098");
		sc.estimateShipping();
		sc.TandC();
		sc.checkOut();
	}
	
	@org.testng.annotations.Test(priority=5)
	public void OrderConfirm() {
		tests=extent.createTest("Checkout order:");
		CheckOut c=new CheckOut(driver);
		c.Billing();
		c.Pickup();
		c.Shipping();
		c.Payment();
		c.PayInfo();
		c.Confirm();
		c.finalConfirm();
	}
	@org.testng.annotations.Test(priority=6)
	public void search() {
		
		tests=extent.createTest("Search box : ");
		Search s=new Search(driver);
		s.searchBox("jeans");
		s.srch();
		
	}
	
	@org.testng.annotations.Test(priority=7)
	public void logoff() {
		tests=extent.createTest("Logout page : ");
		LogOut o=new LogOut(driver);
		o.out();
	}
	
@AfterTest
public void end() {
	extent.flush();
}
	

}
