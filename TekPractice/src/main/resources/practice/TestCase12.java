package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class TestCase12 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://automationexercise.com/");
		String title=driver.getTitle();
		Assert.assertEquals(title, "Automation Exercise");
		driver.findElement(By.xpath("//a[@href='/products']")).click();
		
		WebElement ele1=driver.findElement(By.xpath("(//p[text()='Blue Top'])[1]"));
		Actions act = new Actions(driver);
		act.moveToElement(ele1).perform();
		WebElement ele2 = driver.findElement(By.xpath("(//a[@data-product-id='1'])[2]"));
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(ele2)).click();
		
		//driver.findElement(By.xpath("(//p[text()='Blue Top']/..//a[@data-product-id='1'])[1]")).click();
		driver.findElement(By.xpath("//button[contains(text(),'Continue Shopping')]")).click();
		
		
		WebElement ele3=driver.findElement(By.xpath("(//p[text()='Men Tshirt'])[1]"));
		act.moveToElement(ele3).perform();
		WebElement ele5 = driver.findElement(By.xpath("(//a[@data-product-id='2'])[2]"));
		
		wait.until(ExpectedConditions.visibilityOf(ele5)).click();
		
		driver.findElement(By.xpath("//button[contains(text(),'Continue Shopping')]")).click();
		driver.findElement(By.partialLinkText("Cart")).click();
		
		String pr1="Blue Top";
		String pr2="Men Tshirt";
		String actpr1=driver.findElement(By.linkText("Blue Top")).getText();
		String actpr2=driver.findElement(By.linkText("Men Tshirt")).getText();
		if(pr1.equals(actpr1)) {
			System.out.println("Product 1 is added");
		}
		if(pr2.equals(actpr2)) {
			System.out.println("Product 2 is added");
		}
		driver.quit();
	}

}
