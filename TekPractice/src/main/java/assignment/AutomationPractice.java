package assignment;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;

public class AutomationPractice {

	public static void main(String[] args) throws IOException, InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
		
		driver.get("https://testautomationpractice.blogspot.com/");
		
		Actions action = new Actions(driver);
		
		WebElement table = driver.findElement(By.id("main"));
		
		action.scrollToElement(table).perform();
		List<WebElement> allele = driver.findElements(By.xpath("//a[@href='#']"));
		for(int i=2;;i++) {
		try {
		driver.findElement(By.xpath("//td[.='Portable Charger']/following-sibling::td/input")).click();
		break;
		}
		catch(Exception e) {
			allele.get(i).click();
		//Thread.sleep(2000);
		}
		}
		File temp =driver.findElement(By.xpath("//td[.='Portable Charger']/parent::tr")).getScreenshotAs(OutputType.FILE);
		File src = new File("./file/portablecharger.png");
		FileHandler.copy(temp, src);
		driver.quit();
		
		
		
		
		
	}

}
