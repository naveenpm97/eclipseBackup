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

public class CreateOrganWithPhoneNumber {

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
		
		Row rw =sh.getRow(4);
		
		String orgname = rw.getCell(2).getStringCellValue();
		String industry = rw.getCell(3).getStringCellValue();
		String type = rw.getCell(4).getStringCellValue();
		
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
		
		WebElement induswb=driver.findElement(By.name("industry"));
		Select s = new Select(induswb);
		s.selectByVisibleText(industry);
		
		WebElement typewb=driver.findElement(By.name("accounttype"));
		Select s1 = new Select(typewb);
		s1.selectByVisibleText(type);
		
		driver.findElement(By.xpath("(//input[@name='button' and @accesskey='S'])[1]")).click();
		
		if(driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText().contains(orgname)) {
			System.out.println("Org created successfully");
		}
		else {
			System.out.println("Org not created successfully");
		}
		

		if(driver.findElement(By.id("dtlview_Industry")).getText().contains(industry)) {
			System.out.println(industry+" industry created successfully");
		}
		else {
			System.out.println(industry+" industry not created successfully");
		}
		
		if(driver.findElement(By.id("dtlview_Type")).getText().contains(type)) {
			System.out.println(type+" type created successfully");
		}
		else {
			System.out.println(type+" type not created successfully");
		}
		driver.quit();
	
	
	}

}
