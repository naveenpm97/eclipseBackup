package advanced_Selenium;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Condition_Based_Search_and_Retrive_Data {

	public static void main(String[] args) throws Exception {

		String data1="";
		String data2="";
		String data3="";
		FileInputStream fis = new FileInputStream(".\\file\\TestData.xlsx");
		Workbook wb =WorkbookFactory.create(fis);
		Sheet s=wb.getSheetAt(0);
		int rowlast = s.getLastRowNum();
		for(int i=1;i<=rowlast;i++) {
			String data="";
		try {
		data=s.getRow(i).getCell(0).toString();
		if(data.equals("TC_003")) {
			data1=s.getRow(i).getCell(1).toString();
			data2=s.getRow(i).getCell(2).toString();
			data3=s.getRow(i).getCell(3).toString();
		}
		}
		catch(Exception e) {
		}}
		System.out.println(data1);
		System.out.println(data2);
		System.out.println(data3);
		}
		
		
	}

