package advanced_Selenium;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Using_PropertyFile_ToCreateOrg {

	public static void main(String[] args) throws IOException {

		// 1. create java representation object (fis) of the physical file
		FileInputStream fis = new FileInputStream("C:\\Users\\PM Naveen\\Desktop\\CommonData.properties");
		
		//2.create obj of Properties and load all keys in obj of properties by load()
		
		Properties pobj = new Properties();
		
		//load(obj) loads all keys to pobj
		
		pobj.load(fis);
		
		//3. use getProperty("Key") to get value of parti key
		
		String BROWSER = pobj.getProperty("browser");
		String URL = pobj.getProperty("url");
		String USERNAME = pobj.getProperty("username");
		String PASSWORD = pobj.getProperty("password");
		
		// make driver null (driver obj value is decided at run time )
		//(Run time Polymerphism)
		
		WebDriver driver = null;
		
		if(BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		}
		else if (BROWSER.equals("edge")) {
			//System.setProperty("webdriver.edge.driver", "C:\\Users\\PM Naveen\\eclipse-workspacenew\\TekPractice\\msedgedriver.exe");
			driver = new EdgeDriver();
		}
		// default
		else {
			driver = new ChromeDriver();
		}
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
		
		driver.get(URL);
		
		driver.findElement(By.name("user_name")).sendKeys(USERNAME);
		driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
		
		
		driver.findElement(By.id("submitButton")).click();
		
		driver.findElement(By.xpath("//td[@class='tabUnSelected']/a[.='Organizations']")).click();
		driver.findElement(By.xpath("//img[contains(@title,'Create Organization')]")).click();
		
		Random r = new Random();
		String orgname = "TekPyramid"+r.nextInt(100);
		driver.findElement(By.xpath("//input[@name='accountname']")).sendKeys(orgname);
		
		driver.findElement(By.xpath("(//input[@name='button' and @accesskey='S'])[1]")).click();
		
		if(driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText().contains(orgname)) {
			System.out.println("Org created successfully");
		}
		else {
			System.out.println("Org not created successfully");
		}
		
		driver.quit();
		
		
	}

}
