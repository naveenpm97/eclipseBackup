package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class TestCase14 {

	public static void main(String[] args) {

			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			driver.get("https://automationexercise.com/");
			String title=driver.getTitle();
			if(title.equals("Automation Exercise")) {
				System.out.println("Home page is Displayed");
			}
			
			driver.findElement(By.xpath("(//p[text()='Blue Top']/..//a[@data-product-id='1'])[1]")).click();
			driver.findElement(By.xpath("//u[text()='View Cart']")).click();
			
			String cartpage = driver.findElement(By.xpath("//a[@href='/view_cart']")).getText();
			if(cartpage.contains("Cart")) {
				System.out.println("Cart Page displayed");
			}
			driver.findElement(By.linkText("Proceed To Checkout")).click();
			driver.findElement(By.xpath("//u[text()='Register / Login']")).click();
			String nm="naveen134";
			WebElement name = driver.findElement(By.name("name"));
			name.sendKeys(nm);
			
			driver.findElement(By.xpath("//input[@data-qa='signup-email']")).sendKeys("naveenpm12345@gmail.com");
			driver.findElement(By.xpath("//button[@data-qa='signup-button']")).click();
			
			driver.findElement(By.id("id_gender1")).click();
			driver.findElement(By.id("password")).sendKeys("Nav123@");
			
			WebElement daydp = driver.findElement(By.id("days"));
			Select s = new Select(daydp);
			s.selectByVisibleText("23");
			
			WebElement mondp = driver.findElement(By.id("months"));
			Select s1 = new Select(mondp);
			s1.selectByValue("12");
			
			WebElement ypdp = driver.findElement(By.id("years"));
			Select s2 = new Select(ypdp);
			s2.selectByValue("1997");
			
			driver.findElement(By.id("first_name")).sendKeys("naveen");
			driver.findElement(By.id("last_name")).sendKeys("pm");
			driver.findElement(By.id("company")).sendKeys("TekPyramid");
			driver.findElement(By.id("address1")).sendKeys("Gopalan CoWorks");
			driver.findElement(By.id("address2")).sendKeys("above Reliancemart");
			WebElement cty = driver.findElement(By.id("country"));
			Select s3 = new Select(cty);
			s3.selectByVisibleText("India");
			driver.findElement(By.id("state")).sendKeys("Karnataka");
			driver.findElement(By.id("city")).sendKeys("Bangalore");
			driver.findElement(By.id("zipcode")).sendKeys("560037");
			driver.findElement(By.id("mobile_number")).sendKeys("9876543210");
			driver.findElement(By.xpath("//button[@data-qa='create-account']")).click();
			
			String crtext = driver.findElement(By.xpath("//b[text()='Account Created!']")).getText();
			if(crtext.contains("Account Created!")) {
				System.out.println("Account created successfully");
			}
			
			driver.findElement(By.linkText("Continue")).click();
			
			String loginbt = driver.findElement(By.xpath("//b[text()='naveen134']")).getText();

			if(loginbt.contains(nm)) {
				System.out.println("Login Successfull");
			}
			
			driver.findElement(By.xpath("(//a[@href='/view_cart'])[1]")).click();
			driver.findElement(By.linkText("Proceed To Checkout")).click();
			
			String address = driver.findElement(By.xpath("//li[contains(text(),'560037')]")).getText();
			if(address.contains("567037")) {
				System.out.println("Address verified");
			}
			String propage = driver.findElement(By.xpath("//a[text()='Blue Top']")).getText();
			if(propage.equals("Blue Top")) {
				System.out.println("Product Verified Successfully");
			}
			driver.findElement(By.name("message")).sendKeys("Its very lengthy testcase");
			
			driver.findElement(By.linkText("Place Order")).click();
			
			driver.findElement(By.name("name_on_card")).sendKeys("naveen");
			driver.findElement(By.name("card_number")).sendKeys("5481318033451456");
			driver.findElement(By.name("cvc")).sendKeys("548");
			driver.findElement(By.name("expiry_month")).sendKeys("08");
			driver.findElement(By.name("expiry_year")).sendKeys("2026");
			driver.findElement(By.id("submit")).click();
			String confirmmg = driver.findElement(By.xpath("//b[text()='Order Placed!']")).getText();
			if(confirmmg.contains("Order Placed!")) {
				System.out.println("Order placed successfully");
			}
			
			driver.findElement(By.xpath("//a[@href='/delete_account']")).click();
			String accdelete = driver.findElement(By.xpath("//b[text()='Account Deleted!']")).getText();
			if(accdelete.contains("Account Deleted!")){
				System.out.println("Account Deleted Successfully");
			}
			driver.findElement(By.linkText("Continue")).click();
			driver.quit();
	}
	

}
