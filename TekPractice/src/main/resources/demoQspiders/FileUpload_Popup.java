package demoQspiders;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class FileUpload_Popup {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demoapps.qspiders.com/ui/fileUpload?sublist=0");
		driver.findElement(By.id("fullName")).sendKeys("nav");
		driver.findElement(By.id("emailId")).sendKeys("nav@gmail.com");
		driver.findElement(By.id("password")).sendKeys("nav123@");
		driver.findElement(By.id("mobile")).sendKeys("7894561230");
		WebElement dp=driver.findElement(By.id("city"));
		Select s = new Select(dp);
		s.selectByValue("bg");
		driver.findElement(By.id("resume")).sendKeys("C:\\Users\\PM Naveen\\eclipse-workspacenew\\TekPractice\\file\\twad.pdf");
		WebElement multiple = driver.findElement(By.xpath("//select[@aria-invalid='false']"));
		Select s1 = new Select(multiple);
		if(s1.isMultiple()) {
			s1.selectByValue("HTML");
			s1.selectByIndex(0);
			s1.selectByVisibleText("Javascript");
		}
		driver.findElement(By.id("alert")).click();
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		//driver.quit();
		
		
		
		
	}

}
