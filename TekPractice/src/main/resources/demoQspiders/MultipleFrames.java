package demoQspiders;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleFrames {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demoapps.qspiders.com/ui/frames/nestedWithMultiple?sublist=3");
		WebElement parentfr = driver.findElement(By.xpath("//iframe[@class='w-full h-96']"));
		driver.switchTo().frame(parentfr);
		String email = driver.findElement(By.xpath("//p[text()='Admin@gmail.com']")).getText();
		String pass = driver.findElement(By.xpath("//p[text()='Admin@1234']")).getText();
		WebElement fr1 = driver.findElement(By.xpath("//div[@class='form_container']//iframe"));
		driver.switchTo().frame(fr1);
		WebElement fr2 = driver.findElement(By.xpath("(//div[@class='form-group']//iframe)[1]"));
		driver.switchTo().frame(fr2);
		
		driver.findElement(By.id("email")).sendKeys(email);
		driver.switchTo().parentFrame();
		WebElement fr3 = driver.findElement(By.xpath("(//div[@class='form-group']//iframe)[2]"));
		driver.switchTo().frame(fr3);
		driver.findElement(By.id("password")).sendKeys(pass);
		driver.switchTo().parentFrame();
		WebElement fr4 = driver.findElement(By.xpath("(//div[@class='form-group']//iframe)[3]"));
		driver.switchTo().frame(fr4);
		driver.findElement(By.id("confirm")).sendKeys(pass);
		driver.switchTo().parentFrame();
		WebElement fr5 = driver.findElement(By.xpath("(//div[@class='form-group']//iframe)[4]"));
		driver.switchTo().frame(fr5);
		driver.findElement(By.id("submitButton")).click();
		
		driver.switchTo().defaultContent();
		driver.findElement(By.linkText("Window Alert Frame")).click();
		driver.quit();
	}

}
