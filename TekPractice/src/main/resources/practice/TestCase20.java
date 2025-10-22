package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TestCase20 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://automationexercise.com/");
		String title=driver.getTitle();
		if(title.equals("Automation Exercise")) {
			System.out.println("Home page is Displayed");
		}
		driver.findElement(By.xpath("//a[@href='/products']")).click();
		String prtitle=driver.getTitle();
		if(prtitle.contains("All Products")) {
			System.out.println("All the Products are Displayed");
		}
		driver.findElement(By.id("search_product")).sendKeys("Blue Top");
		driver.findElement(By.id("submit_search")).click();
		WebElement ele=driver.findElement(By.xpath("//p[text()='Blue Top']"));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		System.out.println(wait.until(ExpectedConditions.visibilityOf(ele)).isDisplayed());
		driver.findElement(By.xpath("(//p[text()='Blue Top']/..//a[@data-product-id='1'])[1]")).click();
		driver.findElement(By.xpath("//u[text()='View Cart']")).click();
		
		String cartpage = driver.findElement(By.xpath("//a[@href='/view_cart']")).getText();
		if(cartpage.contains("Cart")) {
			System.out.println("Cart Page displayed");
		}
		driver.findElement(By.linkText("Proceed To Checkout")).click();
		driver.findElement(By.xpath("//u[text()='Register / Login']")).click();
		driver.findElement(By.xpath("//input[@data-qa='login-email']")).sendKeys("naveenpm12345@gmail.com@gmail.com");
		driver.findElement(By.name("password")).sendKeys("Nav123@");
		driver.findElement(By.xpath("//button[@data-qa='login-button']")).click();
		
		driver.findElement(By.partialLinkText("Cart")).click();
		System.out.println(driver.findElement(By.xpath("//a[@href='/product_details/1']")).isDisplayed());
		driver.quit();
		
		
	
	
	
	
	
	
	
	}

}
