package iframes;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;

public class SwitchBetweenFrames {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
		driver.get("file:///C:/Users/PM%20Naveen/Desktop/iframe.html");
		
		WebElement iframe1 = driver.findElement(By.id("if1"));
		
		//to switchto frame
		
		driver.switchTo().frame(iframe1);
		List<WebElement> radio =driver.findElements(By.xpath("//input[@type='radio']"));
		
		for(WebElement e : radio) {
			e.click();
		}
		driver.switchTo().parentFrame();
		FluentWait fw = new FluentWait(driver);
		fw.pollingEvery(Duration.ofSeconds(1))
		.withTimeout(Duration.ofSeconds(25));
		
		WebElement iframe3 = driver.findElement(By.id("if2"));
		fw.until(ExpectedConditions.visibilityOf(iframe3));
		driver.switchTo().frame(iframe3);
		driver.findElement(By.xpath("//section[text()='Frames']")).click();
		
		
		
		WebElement element1 = driver.findElement(By.xpath("//section[text()='iframes']"));
		/*WebElement iframebutton = (WebElement)*/fw.until(ExpectedConditions.elementToBeClickable(element1));
		element1.click();
		
		WebElement iframe2 = driver.findElement(By.xpath("//iframe[@class='w-full h-96']"));
		
		driver.switchTo().frame(iframe2);
		
		driver.findElement(By.id("username")).sendKeys("nav");
		driver.findElement(By.id("password")).sendKeys("nav@123");
		driver.findElement(By.id("submitButton")).click();
		driver.quit();
		
	}

}
