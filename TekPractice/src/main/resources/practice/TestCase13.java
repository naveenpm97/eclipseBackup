 package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestCase13 {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://automationexercise.com/");
		String title=driver.getTitle();
		if(title.equals("Automation Exercise")) {
			System.out.println("Home page is Displayed");
		}
		driver.findElement(By.xpath("//a[@href='/product_details/1']")).click();
		String propage = driver.findElement(By.xpath("//h2[text()='Blue Top']")).getText();
		if(propage.equals("Blue Top")) {
			System.out.println("Product page is Displayed Successfully");
		}
		WebElement qua = driver.findElement(By.id("quantity"));
		qua.clear();
		qua.sendKeys("4");
		driver.findElement(By.xpath("//button[@type='button']")).click();
		driver.findElement(By.xpath("(//a[@href='/view_cart'])[2]")).click();
		String procart = driver.findElement(By.linkText("Blue Top")).getText();
		String quantity = driver.findElement(By.xpath("//button[text()='4']")).getText();
		if(procart.equals("Blue Top")) {
			if(quantity.equals("4")) {
				System.out.println("Product and quantity in cart is correct and verified");
			}
		}
		
		driver.quit();
	}

}
