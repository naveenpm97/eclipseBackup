package advanced_Selenium;


import java.io.FileReader;
import java.time.Duration;
import java.util.Random;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class Pass_Data_Using_Json_File {

	
	// Passing CommonData in json file
	
	public static void main(String[] args) throws Throwable {

		//1. create Obj of JSONParser
		
		JSONParser jp = new JSONParser();
		
		//2. use parse(Java obj of Physical file) ---> to convert json file to Object obj
		 // only FileReader
		Object obj = jp.parse(new FileReader("C:\\Users\\PM Naveen\\Desktop\\Data\\JSONCommonData.json"));
		
		//3. now we need to downcast Object obj to JSONObject class (which is similar to HashMap(key value Structure)
		
		JSONObject jobj = (JSONObject) obj;  // downcasting(to change data to key value pair)
		
		//4. use get("key") to fetch  value with respect to key
		
		//return type is object so cast to which type we need
		
		String BROWSER =jobj.get("browser").toString();
		String URL = (String) jobj.get("url");
		String USERNAME = jobj.get("username").toString();
		String PASSWORD = jobj.get("password").toString();
		long TIMEOUT = (Long) jobj.get("timeout"); // we can change Non primitive to primitive directly
		
	     //Long.valueOf(TIMEOUT) Non primitive to primitive we need to use valueof()
		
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
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(TIMEOUT));
		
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
