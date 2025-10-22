package contactTest;

import java.io.FileInputStream;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;
import java.util.Properties;
import java.util.Random;

import javax.annotation.processing.SupportedSourceVersion;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class CreateContactWithSupportDateTest {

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
		
		Row rw =sh.getRow(4);
		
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
		
		
		WebElement stdatewe =driver.findElement(By.name("support_start_date"));
		
		WebElement enddatewe =driver.findElement(By.name("support_end_date"));
		
		//Using Java to find systemdate
		
		Date d = new Date();
		
		SimpleDateFormat sim = new SimpleDateFormat("yyyy-MM-dd");  // MM should be caps
		String actdate = sim.format(d);
		Calendar cal = sim.getCalendar();
		cal.add(Calendar.DAY_OF_MONTH,30);
		String expdate= sim.format(cal.getTime());
		
		stdatewe.clear();
		stdatewe.sendKeys(actdate);
		enddatewe.clear();
		enddatewe.sendKeys(expdate);
		
		System.out.println(actdate);
		driver.findElement(By.xpath("(//input[@name='button' and @accesskey='S'])[1]")).click();
		
		if(driver.findElement(By.xpath("//span[@class='dvHeaderText']")).getText().contains(lastname)) {
			System.out.println(lastname+" contact created successfully");
		}
		else {
			System.out.println(lastname+" contact created successfully");
		}
		
		if(driver.findElement(By.id("dtlview_Support Start Date")).getText().equals(actdate)) {
			System.out.println(lastname+" contact with support start date "+actdate+" created successfully");
		}
		else {
			System.out.println(lastname+" contact with support start date "+actdate+" not created successfully");
		}
		if(driver.findElement(By.id("dtlview_Support End Date")).getText().equals(expdate)) {
			System.out.println(lastname+" contact with support end date "+expdate+" created successfully");
		}
		else {
			System.out.println(lastname+" contact with support end date "+expdate+" not created successfully");
		}
		
		driver.quit();
	
	
	}

}
