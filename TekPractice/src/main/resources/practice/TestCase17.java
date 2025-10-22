package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class TestCase17 {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://automationexercise.com/");
		String title=driver.getTitle();
		Assert.assertEquals(title, "Automation Exercise");
		driver.findElement(By.xpath("//a[@href='/products']")).click();
		driver.findElement(By.xpath("(//p[text()='Blue Top']/..//a[@data-product-id='1'])[1]")).click();
		driver.findElement(By.xpath("//button[contains(text(),'Continue Shopping')]")).click();
		driver.findElement(By.partialLinkText("Cart")).click();
		
		driver.findElement(By.xpath("//a[@class='cart_quantity_delete']")).click();
		String empty =driver.findElement(By.xpath("//b[text()='Cart is empty!']")).getText();
		if(empty.contains("Cart is empty!")){
			System.out.println("Cart is empty");
		}
		driver.quit();
	}

}
