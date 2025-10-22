package orgTest;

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
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class CreateOrganWithTypeTest {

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
		
		Sheet sh =wb.getSheet("Organization");
		
		Row rw =sh.getRow(7);
		
		String orgname = rw.getCell(2).getStringCellValue();
		String phone = rw.getCell(5).getStringCellValue();
		
		wb.close();
		//Random class
		
		Random r = new Random();
		orgname = orgname+r.nextInt(1000);
		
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
		
		driver.findElement(By.xpath("//td[@class='tabUnSelected']/a[.='Organizations']")).click();
		driver.findElement(By.xpath("//img[contains(@title,'Create Organization')]")).click();
		
		
		driver.findElement(By.xpath("//input[@name='accountname']")).sendKeys(orgname);
		
		
		driver.findElement(By.id("phone")).sendKeys(phone);
		
			
		driver.findElement(By.xpath("(//input[@name='button' and @accesskey='S'])[1]")).click();
		
		if(driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText().contains(orgname)) {
			System.out.println("Org created successfully");
		}
		else {
			System.out.println("Org not created successfully");
		}
		

		if(driver.findElement(By.id("dtlview_Phone")).getText().contains(phone)) {
			System.out.println("org with phonenumber "+phone+" created successfully");
		}
		else {
			System.out.println("org with phonenumber "+phone+" not created successfully");		
			}
		if(driver.findElement(By.id("dtlview_Organization Name")).getText().equals(orgname)) {
			System.out.println("org with "+orgname+" created successfully");
		}
		else {
			System.out.println("org with "+orgname+" not created successfully");		
			}
		
		driver.quit();
	
	
	}

}
