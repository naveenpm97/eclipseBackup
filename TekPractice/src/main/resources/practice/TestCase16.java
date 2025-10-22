package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class TestCase16 {

	public static void main(String[] args) {

			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.get("https://automationexercise.com/");
			String title=driver.getTitle();
			if(title.equals("Automation Exercise")) {
				System.out.println("Home page is Displayed");
			}
			
			driver.findElement(By.xpath("//a[@href='/login']")).click();
			driver.findElement(By.xpath("//input[@data-qa='login-email']")).sendKeys("naveenpm1234@gmail.com");
			driver.findElement(By.name("password")).sendKeys("Nav123@");
			driver.findElement(By.xpath("//button[@data-qa='login-button']")).click();
			
			driver.findElement(By.xpath("(//p[text()='Blue Top']/..//a[@data-product-id='1'])[1]")).click();
			driver.findElement(By.xpath("//u[text()='View Cart']")).click();
			
			String cartpage = driver.findElement(By.xpath("//a[@href='/view_cart']")).getText();
			if(cartpage.contains("Cart")) {
				System.out.println("Cart Page displayed");
			}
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
