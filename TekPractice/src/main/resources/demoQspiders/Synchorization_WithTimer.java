package demoQspiders;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Synchorization_WithTimer {

	public static void main(String[] args) {


		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demoapps.qspiders.com/ui/progress/element?sublist=2&scenario=1");
		driver.findElement(By.xpath("//section//input[@placeholder='Enter time in seconds']")).sendKeys("75");
		WebElement startbt = driver.findElement(By.xpath("//button[text()='Start']"));
		startbt.click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		System.out.println(wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//p[text()='Do you like Automation']"))).getText());
		
	
	}

}
