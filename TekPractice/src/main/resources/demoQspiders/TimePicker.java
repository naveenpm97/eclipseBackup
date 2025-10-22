package demoQspiders;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TimePicker {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demoapps.qspiders.com/ui/timePick?sublist=0");
	//	driver.findElement(By.xpath("//button//*[local-name()='svg']")).click();
		driver.findElement(By.xpath("//button//*[local-name()='svg']")).click();
		
		driver.findElement(By.xpath("//ul[@aria-label='Select hours']//li[text()='05']")).click();
		driver.findElement(By.xpath("//ul[@aria-label='Select minutes']//li[text()='10']")).click();
		driver.findElement(By.xpath("//ul[@aria-label='Select meridiem']//li[text()='AM']")).click();
		Thread.sleep(3000);
		System.out.println(driver.findElement(By.xpath("//input[@aria-invalid='false']")).getAttribute("value"));
		driver.quit();
		
		
		
		
	}

}
