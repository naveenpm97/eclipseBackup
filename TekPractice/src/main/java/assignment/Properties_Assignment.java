package assignment;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Properties_Assignment {

	public static void main(String[] args) throws IOException, InterruptedException {

		FileInputStream fis = new FileInputStream("C:\\Users\\PM Naveen\\Desktop\\PropertyTask.properties");
		
		Properties pobj = new Properties();
		
		pobj.load(fis);
		
		String BROWSER=pobj.getProperty("browser");
		String URL1=pobj.getProperty("url1");
		String URL2=pobj.getProperty("url2");
		String EMAIL=pobj.getProperty("email");
		String PASSWORD=pobj.getProperty("password");
		
		WebDriver driver = null;
		
		if(BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		}
		else if(BROWSER.equals("edge")) {
			driver = new EdgeDriver();
		}
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
		
		driver.get(URL1);
		
		driver.findElement(By.id("Email")).sendKeys(EMAIL);
		driver.findElement(By.id("Password")).sendKeys(PASSWORD);
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
		
		String acc1 = driver.findElement(By.xpath("//a[@href='/customer/info' and contains( .,'rajubai')]")).getText();
		if(acc1.contains("rajubai12")){
			System.out.println("We are in Demo Web Shop homePage");
		}
		else{
			System.out.println("We are not in Demo Web Shop homePage");
		}
		
		FileInputStream fis1 = new FileInputStream(".//file//TestScriptData.xlsx");
		
		Workbook wb=WorkbookFactory.create(fis1);
		Sheet s=wb.getSheetAt(0);
		int rowlast = s.getLastRowNum();
		
		for(int i =1;i<=rowlast;i++) {
		String data=s.getRow(i).getCell(0).toString();
		driver.findElement(By.id("small-searchterms")).sendKeys(data);
		driver.findElement(By.xpath("//input[@value='Search']")).click();
		Thread.sleep(2000);
		}
		
		Thread.sleep(5000);
		
		driver.navigate().to(URL2);
		
		WebElement emailtx= driver.findElement(By.id("Email"));
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(25));
		wait.until(ExpectedConditions.visibilityOf(emailtx));
		emailtx.sendKeys(EMAIL);
		
		driver.findElement(By.id("Password")).sendKeys(PASSWORD);
		
		driver.findElement(By.xpath("//span[.='Login']")).click();
		
		String acc2 = driver.findElement(By.xpath("//h3[contains(.,'raju')]")).getText();
		
		if(acc2.contains("raju")){
			System.out.println("We are in ShoppersStack homePage");
		}
		else{
			System.out.println("We are not in ShoppersStack homePage");
		}
		
		driver.quit();
		
		
	}

}
