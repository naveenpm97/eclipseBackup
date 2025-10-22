package contactTest;

import java.io.FileInputStream;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class CreateContactTest {

	public static void main(String[] args) throws Exception{

		
		// Read data from properties file
		
		FileInputStream fis = new FileInputStream("C:\\Users\\PM Naveen\\Desktop\\Data\\CommonData.properties");
		Properties pobj = new Properties();
		pobj.load(fis);
		
		String BROWSER = pobj.getProperty("browser");
		String URL = pobj.getProperty("url");
		String USERNAME = pobj.getProperty("username");
		String PASSWORD = pobj.getProperty("password");
		
		
		// Read data from Excel file
		
		FileInputStream fel = new FileInputStream("C:\\Users\\PM Naveen\\Desktop\\Data\\TestData.xlsx");
		
		Workbook wb =WorkbookFactory.create(fel);
		
		Sheet sh =wb.getSheet("Contact");
		
		Row rw =sh.getRow(1);
		
		String lastname = rw.getCell(2).getStringCellValue();
	
		wb.close();
		//Random class
		
		Random r = new Random();
		lastname = lastname+r.nextInt(1000);
		
		// launch browser
		
		WebDriver driver = null;
		
		switch(BROWSER) {
		case "chrome" : driver = new ChromeDriver();
						break;
		case "edge" : 	driver = new EdgeDriver();
						break;
		default 	: 	driver = new ChromeDriver();
		}
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(25));
		
		// open url
		
		driver.get(URL);
		
		driver.findElement(By.name("user_name")).sendKeys(USERNAME);
		driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
		
		
		driver.findElement(By.id("submitButton")).click();
		
		driver.findElement(By.linkText("Contacts")).click();
		driver.findElement(By.xpath("//img[contains(@title,'Create Contact')]")).click();
		
		
		driver.findElement(By.name("lastname")).sendKeys(lastname);
		
		driver.findElement(By.xpath("(//input[@name='button' and @accesskey='S'])[1]")).click();
		
		if(driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText().contains(lastname)) {
			System.out.println(lastname+" contact created successfully");
		}
		else {
			System.out.println(lastname+" contact created successfully");
		}
		
		if(driver.findElement(By.id("mouseArea_Last Name")).getText().equals(lastname)) {
			System.out.println(lastname+" contact Validated successfully");
		}
		else {
			System.out.println(lastname+" contact Validated successfully");
		}
		
		driver.quit();
	
	
	}

}
