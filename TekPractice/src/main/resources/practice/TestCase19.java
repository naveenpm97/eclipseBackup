package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class TestCase19 {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://automationexercise.com/");
		String title=driver.getTitle();
		Assert.assertEquals(title, "Automation Exercise");
		driver.findElement(By.xpath("//a[@href='/products']")).click();
		String brand = driver.findElement(By.xpath("//h2[text()='Brands']")).getText();
		if(brand.contains("BRANDS")) {
			System.out.println("Brands category is present");
		}
		driver.findElement(By.xpath("//a[text()='Polo']")).click();
		String polobr = driver.findElement(By.xpath("//h2[text()='Brand - Polo Products']")).getText();
		if(polobr.contains("POLO")) {
			System.out.println("we are in Polo Brand page");
		}
		driver.findElement(By.xpath("//a[text()='H&M']")).click();
		String hmbr = driver.findElement(By.xpath("//h2[text()='Brand - H&M Products']")).getText();
		if(hmbr.contains("H&M")) {
			System.out.println("we are in H&M Brand page");
		}
		
		driver.quit();
		
		
		
		
		
	}

}
