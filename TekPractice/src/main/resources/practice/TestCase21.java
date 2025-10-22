package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TestCase21 {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://automationexercise.com/");
		String title=driver.getTitle();
		if(title.equals("Automation Exercise")) {
			System.out.println("Home page is Displayed");
		}
		driver.findElement(By.xpath("//a[@href='/product_details/1']")).click();
		String prtitle=driver.getTitle();
		if(prtitle.contains("All Products")) {
			System.out.println("All the Products are Displayed");
		}
		String propage = driver.findElement(By.xpath("//h2[text()='Blue Top']")).getText();
		if(propage.equals("Blue Top")) {
			System.out.println("Product page is Displayed Successfully");
		}
		String review = driver.findElement(By.xpath("//a[@href='#reviews']")).getText();
		if(review.contains("Write Your Review")) {
			System.out.println("Write Your Review is visible");
		}
		driver.findElement(By.id("name")).sendKeys("naveen");
		driver.findElement(By.id("email")).sendKeys("naveen123@gmail.com");
		driver.findElement(By.id("review")).sendKeys("Product quality is not good");
		driver.findElement(By.id("button-review")).click();
		WebElement thankel = driver.findElement(By.xpath("//span[text()='Thank you for your review.']"));
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15));
		System.out.println(wait.until(ExpectedConditions.visibilityOf(thankel)).isDisplayed());
		driver.quit();
	}

}
