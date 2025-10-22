package demoQspiders;

import java.time.Duration;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Browser_Windows_Popup {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demoapps.qspiders.com/ui/browser?sublist=0");
		String parent =driver.getWindowHandle();	
		driver.findElement(By.xpath("//h2[text()='Watches']/..//button[text()='view more']")).click();
		Set<String>allid=driver.getWindowHandles();
		
		for(String id:allid) {
			String title=driver.switchTo().window(id).getTitle();
			if(title.contains("Luxury Watch")) {
				int i=1; 
				while(i<4) {
				driver.findElement(By.xpath("//button[text()='Add to Cart']")).click();
				i++;
			}
			driver.findElement(By.xpath("//*[local-name()='svg']//*[name()='path']")).click();
			System.out.println(driver.findElements(By.xpath("//img[@alt='Luxury Watch']")).size());
			}
			}
		driver.quit();
		
		}
		
		
		
		
	}

