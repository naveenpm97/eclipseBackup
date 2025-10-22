package demoQspiders;

import java.time.Duration;
import java.util.Arrays;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Auth_Notification {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demoapps.qspiders.com/ui/auth?sublist=0");
		WebElement loginbt =  driver.findElement(By.linkText("Login"));
		String url =loginbt.getAttribute("href");
		String ur []=url.split("//");
		url=ur[0]+"//admin:admin@"+ur[1];
		driver.get(url);
	
	
	
	
	
	
	
	}

}
