package advanced_Selenium;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Multiple_Data_in_Excel_File {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {

		FileInputStream fis = new FileInputStream(".\\file\\TestData.xlsx");
		// use workkbookfactory class (create() returns obj of Workbook interface )
		/**
		 * means create() - create obj based on type of file used 
		 * 
		 * Only WorkbookFactory is class and other all are interface
		 * 
		 * <<Workbook >>   
		 * <<Sheet>>
		 * <<Row>>
		 * <<Cell>>
		 * 
		 * wb = new HSSFWorkbook(); for xls - class :this class is upcasted with Workbook<<i>> because this class implement workbook   
		 * wb = new XSSFWorkbook(); for xlsx- class :this class is upcasted with Workbook<<i>> because this class implement workbook
		 */
		
		Workbook wb = WorkbookFactory.create(fis);
		
		// import apache poi ss
		
		Sheet s= wb.getSheet("Multidata");
		
		int rowLast = s.getLastRowNum();
		
		for(int i=1,j;i<=rowLast;i++) {
			j=1;
			Row r= s.getRow(i);
			
			 
			System.out.println("data"+i+j+++" = \n" +r.getCell(0).getStringCellValue());
			System.out.println("data"+i+j+" =\n " +r.getCell(1).getStringCellValue());
			 
		}
		
		wb.close(); // we need to close workbook
		
		
		
	}

}
