package worldometer;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Coronavirus_Data {

	public static void main(String[] args) {

		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
		driver.get("https://www.worldometers.info/coronavirus/");
		
		WebElement element1 = driver.findElement(By.xpath("//div[@id='coronavirus-cases-daily']"));
		Actions action=new Actions(driver);
		action.moveToElement(element1).perform();
		
		WebElement graph = driver.findElement(By.xpath("//*[name()='svg']/descendant::*[name()='rect' and @class='highcharts-point']"));
		action.moveToElement(graph).perform();
		
		
	
	}

}
