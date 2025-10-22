package demoQspiders;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Synchorization_ProgessBar {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demoapps.qspiders.com/ui/progress?sublist=0");
		
		WebElement startbt = driver.findElement(By.xpath("//button[text()='Start']"));
		startbt.click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(100));
		
		for(;;) {
			driver.findElement(By.xpath("//button[text()='Pause']")).click();	
			try{
			driver.findElement(By.xpath("//div[contains(@style,'width: 9')]"));
			break;
			}
			catch(Exception e){
				startbt.click();
				Thread.sleep(3000);
			}
			}
			
		String progress=driver.findElement(By.xpath("//div[@class='w-full p-4']//span")).getText();
		
		
		
		
		
		
	}

}
