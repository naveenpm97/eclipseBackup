package practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TestCase18 {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://automationexercise.com/");
		String title=driver.getTitle();
		if(title.equals("Automation Exercise")) {
			System.out.println("Home page is Displayed");
		}
		String category = driver.findElement(By.xpath("//h2[text()='Category']")).getText();
		if(category.contains("CATEGORY")) {
			System.out.println("Category is Displayed");
		}
		driver.findElement(By.xpath("//a[@href='#Women']")).click();
		driver.findElement(By.xpath("//a[@href='/category_products/1']")).click();
		String text =  driver.findElement(By.xpath("//h2[text()='Women - Dress Products']")).getText();
		if(text.contains("DRESS")){
			System.out.println("We are in Women - Dress Products Page");
		}
		
		driver.findElement(By.xpath("//a[@href='#Men']")).click();
		driver.findElement(By.xpath("//a[@href='/category_products/3']")).click();
		String text1 =  driver.findElement(By.xpath("//h2[text()='Men - Tshirts Products']")).getText();
		if(text1.contains("TSHIRTS")){
			System.out.println("We are in Women - Dress Products Page");
		}
		driver.quit();
	}

}
