package demoQspiders;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class NewWindowSwitching {

	public static void main(String[] args) throws Exception {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demoapps.qspiders.com/ui/browser?sublist=0");
		String parentid = driver.getWindowHandle();
		driver.findElement(By.xpath("(//button[text()='view more'])[1]")).click();
		Set<String> allid=driver.getWindowHandles();
		for(String id:allid) {
			String title= driver.switchTo().window(id).getTitle();
			if(title.contains("Luxury Watch")) {
				driver.findElement(By.xpath("//button[text()='Add to Cart']")).click();
				driver.close();
			}	
		}
		driver.switchTo().window(parentid);
		driver.findElement(By.linkText("New Tab")).click();
		WebElement elenew = driver.findElement(By.xpath("(//div//button[text()='view more'])[2]"));
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].click()", elenew);
		Thread.sleep(3000);
		driver.quit();
		
	}

}
