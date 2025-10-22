package assignment;

		import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

		public class MockTask1 {

			public static void main(String[] args) throws Exception {

				WebDriver driver = new ChromeDriver();
				driver.manage().window().maximize();
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
				WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(25));
				driver.get("https://demowebshop.tricentis.com/");
				
				driver.findElement(By.linkText("Log in")).click();
				
				driver.findElement(By.id("Email")).sendKeys("naveen1234@gmail.com");
				driver.findElement(By.name("Password")).sendKeys("123456");
				
				driver.findElement(By.xpath("//input[@value='Log in']")).click();
				
				JavascriptExecutor js = (JavascriptExecutor) driver;
				
				WebElement comp=driver.findElement(By.xpath("//ul[@class='top-menu']/descendant::a[contains(.,'Computers') and @href='/computers']"));
				js.executeScript("arguments[0].click()",comp);
				
				WebElement desktop = driver.findElement(By.xpath("//div[@class='page-body']/descendant::h2/a[@href='/desktops']"));
				js.executeScript("arguments[0].click()",desktop);
				
				
//				Actions action = new Actions(driver);
//				action.scrollByAmount(0, 800).perform();			
				WebElement pr1=driver.findElement(By.xpath("//a[.='Build your own cheap computer']/ancestor::div[@class='details']/descendant::input"));
				js.executeScript("arguments[0].click()",pr1);
				
				
				WebElement add=driver.findElement(By.xpath("//input[@class='qty-input']/following-sibling::input[@value='Add to cart']"));
				
				
				js.executeScript("arguments[0].click()",add);
				
				File temp=driver.findElement(By.xpath("//p[@class='content']")).getScreenshotAs(OutputType.FILE);
				File src = new File("./file/Notification.png");
				FileHandler.copy(temp, src);
				
			//	action.scrollByAmount(0, 1500).perform();
				
				driver.findElement(By.xpath("//a[.='Build your own expensive computer']/ancestor::div[@class='details']/descendant::input[@value='Add to cart']")).click();
				
				WebElement add1=driver.findElement(By.xpath("//input[@class='qty-input']/following-sibling::input[@value='Add to cart']"));
				wait.until(ExpectedConditions.visibilityOf(add1));
				
				add1.click();
				
				WebElement cart=driver.findElement(By.xpath("//span[.='Shopping cart']"));
				
				js.executeScript("arguments[0].click()",cart);
				
				
				File temp1= driver.findElement(By.xpath("//div[@class='total-info']")).getScreenshotAs(OutputType.FILE);
				File src1=new File("./file/total.png");
				FileHandler.copy(temp1, src1);
				
				
				driver.quit();	
			}	
	}
