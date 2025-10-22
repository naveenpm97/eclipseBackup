package demoQspiders;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FileUpload_Button {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demoapps.qspiders.com/ui/fileUpload/custom?sublist=1");
		driver.findElement(By.id("fullName")).sendKeys("nav");
		driver.findElement(By.id("emailId")).sendKeys("nav@gmail.com");
		driver.findElement(By.id("password")).sendKeys("nav123@");
		driver.findElement(By.id("mobile")).sendKeys("7894561230");
		WebElement dp=driver.findElement(By.id("city"));
		Select s = new Select(dp);
		s.selectByValue("bg");
		WebElement ele1=driver.findElement(By.xpath("//div[text()='Upload File']"));
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
		wait.until(ExpectedConditions.visibilityOf(ele1)).sendKeys("C:\\\\Users\\\\PM Naveen\\\\eclipse-workspacenew\\\\TekPractice\\\\file\\\\twad.pdf");
		WebElement multiple = driver.findElement(By.xpath("//select[@aria-invalid='false']"));
		Select s1 = new Select(multiple);
		if(s1.isMultiple()) {
			s1.selectByValue("HTML");
			s1.selectByIndex(0);
			s1.selectByVisibleText("Javascript");
		}
		driver.findElement(By.id("alert")).click();
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		driver.quit();
		
	}

}
