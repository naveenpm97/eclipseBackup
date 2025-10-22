package autoSuggestion;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Cannot_Inspect {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.flipkart.com/");
		driver.findElement(By.name("q")).sendKeys("shoes");
		
		//now we have to go to source and pause and then inspect
		
		driver.findElement(By.xpath("//div[contains(text(),'Chunky Soles: Trending Now')]")).click();
		Thread.sleep(5000);
		driver.quit();
	}

}
