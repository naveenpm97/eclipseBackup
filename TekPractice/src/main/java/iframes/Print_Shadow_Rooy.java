package iframes;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Print_Shadow_Rooy {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
		driver.get("https://demoapps.qspiders.com/ui/print?sublist=0");
		String parentid = driver.getWindowHandle();
		
		driver.findElement(By.xpath("//button[text()='Print this out!']")).click();
		Set<String> allid = driver.getWindowHandles();
	
		for(String id : allid) {
			driver.switchTo().window(id);
			if(driver.getTitle().contains("Authentication Popup")){
			break;	
			}
		}
		
		driver.findElement(By.tagName("//print-preview-app")).getShadowRoot();
	
	
	
	
	
	
	}

}
