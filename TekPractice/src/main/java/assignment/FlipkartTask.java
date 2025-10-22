package assignment;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.locators.RelativeLocator;

public class FlipkartTask {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
		
		driver.get("https://www.flipkart.com/");
		driver.findElement(By.xpath("//a[@aria-label='Fashion']")).click();
		
		WebElement mendp=driver.findElement(By.xpath("//span[.='Men']"));
		Actions action = new Actions(driver);
		action.moveToElement(mendp).perform();
		Thread.sleep(5000);
		
		
		//1
//		WebElement women = driver.findElement(By.xpath("//span[.='Men']/following-sibling::span[.='Women']"));
//		Thread.sleep(5000);
//		driver.findElement(By.linkText("Kurtas & Kurtis")).click();
//		Thread.sleep(5000);
		
		
		
		//2
		/*WebElement women=*/driver.findElement(RelativeLocator.with(By.tagName("span")).near(By.xpath("//span[.='Men']"))).click();
		//action.moveToElement(women).perform();
		driver.findElement(By.linkText("Kurtas & Kurtis")).click();		
		
		
//		driver.quit();
	
	
	
	
	
	
	
	
	
	}

}
