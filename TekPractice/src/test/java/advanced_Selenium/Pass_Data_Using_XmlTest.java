package advanced_Selenium;

import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;
import org.testng.xml.XmlTest;

// DON'T RUN HERE (CLASS) CREATE XML SUITE FILE ADD PARAMETERS THERE AND RUN THERE

// Here we use TestNG to read data from xml
// in xml all data are stored in string so no numeric allowed

public class Pass_Data_Using_XmlTest {

	@Test
	public void runFile_in_Suite_Not_Here(XmlTest test) {
		// XMLTest class is present in testng (which is used to fetch data from xml)
		String BROWSER =test.getParameter("browser");
		String URL =test.getParameter("url");
		String USERNAME = test.getParameter("username");
		String PASSWORD = test.getParameter("password");
		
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
