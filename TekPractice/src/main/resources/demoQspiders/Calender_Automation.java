package demoQspiders;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Calender_Automation {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demoapps.qspiders.com/ui/datePick?sublist=0");
		
		driver.findElement(By.xpath("(//*[local-name()='svg']//*[name()='path'])[1]")).click();
		for(int i=0;;i++) {
		try {
		driver.findElement(By.xpath("//div[text()='November 2025']/../..//div[text()='19']")).click();
		Thread.sleep(3000);
		break;
		}
		catch(Exception e) {
			driver.findElement(By.xpath("//button[@aria-label='Next Month']")).click();
		}
		}
		driver.quit();
		}

}
