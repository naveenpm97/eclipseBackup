package demoQspiders;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScrollAction {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demoapps.qspiders.com/ui/scroll/newTabVertical");
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("document.scrollTo(0, 500);"); // choose executescript(String script) and remove everything inside
		Thread.sleep(3000);
		//driver.quit();
	}

}
