package ShadowRoot;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Nested_ShadowRoot_Open {
	/*
	 * For Shadow root open 
	 * identify shadow host and use getShadowRoot() and store it in element
	 * from that element find particular element by direct locators or css selector (no xpath)
	 * 
	 */
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
		driver.get("chrome://downloads/");
		
		SearchContext parentsh = driver.findElement(By.xpath("//downloads-manager")).getShadowRoot();
		WebElement sr1 = parentsh.findElement(By.id("toolbar"));
		
		SearchContext sh1 = sr1.getShadowRoot();
		WebElement sr2 = sh1.findElement(By.id("toolbar"));
		
		SearchContext sh2 = sr2.getShadowRoot();
		WebElement sr3 = sh2.findElement(By.id("search"));
		
		SearchContext sh3 = sr3.getShadowRoot();	
		sh3.findElement(By.id("searchInput")).sendKeys("Very difficult to find");
		
		Thread.sleep(5000);
		driver.quit();
	}

}
