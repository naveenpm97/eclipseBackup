package practice_Data_Driven;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;
import java.util.Set;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Using_PropertiesFile {

	public static void main(String[] args) throws Throwable{

		FileInputStream fis = new FileInputStream(".\\Data\\EbayCommonData.properties");
		Properties prop = new Properties();
		prop.load(fis);
		String BROWSER =prop.getProperty("browser");
		String URL =prop.getProperty("url");
		String USERNAME =prop.getProperty("username");
		String PASSWORD =prop.getProperty("password");
		
		WebDriver driver = null;
		
		switch(BROWSER) {
		case "chrome" : driver = new ChromeDriver();
						break;
		case "edge" : driver = new EdgeDriver();
					  break;
		default : driver = new ChromeDriver();
		}
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
		driver.get(URL);
		Thread.sleep(5000);	
		driver.findElement(By.id("userid")).sendKeys(USERNAME);
		driver.findElement(By.id("signin-continue-btn")).click();
		Thread.sleep(5000);		
		driver.findElement(By.id("pass")).sendKeys(PASSWORD);
		driver.findElement(By.id("sgnBt")).click();
		
		driver.findElement(By.id("passkeys-cancel-btn")).click();
		
		FileInputStream fex = new FileInputStream("./file/TestScriptData.xlsx");
		
		Workbook wb = WorkbookFactory.create(fex);
		
		Sheet s=wb.getSheetAt(0);
		
		int rowLast = s.getLastRowNum();
		
		for(int i =1;i<=rowLast;i++) {
			
			String data =s.getRow(i).getCell(0).toString();
			
			driver.findElement(By.xpath("//input[@title='Search']")).sendKeys(data);
			driver.findElement(By.xpath("//button[@type='submit']")).click();
			
			String parentid =driver.getWindowHandle();
			driver.findElement(By.xpath("//li[@data-gr4='"+i+"']")).click();
			
			Set<String> allid = driver.getWindowHandles();
			allid.remove(parentid);
			
			for(String id:allid) {
				driver.switchTo().window(id);
			}
			driver.findElement(By.xpath("//span[@class='add-to-watch-list']/button")).click();
			
		}
		
		
		
		
	}

}
