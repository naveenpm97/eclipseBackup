package advanced_Selenium;

import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Write_Data_To_Excel_File {

	public static void main(String[] args) throws Exception{

		
		Workbook wb = WorkbookFactory.create(new FileInputStream(".\\file\\TestData.xlsx"));
		
		Sheet s= wb.getSheetAt(0);  // INDEX value of sheet
		
		Row r =s.getRow(1);
		
		int lastcell = r.getLastCellNum(); // gives current row (lastcell value cell )+1
		
		Cell c =r.createCell(lastcell);
		c.setCellType(CellType.STRING);
		c.setCellValue("PASS");
		
		
		// to write on excel
		
		FileOutputStream fos = new FileOutputStream(".\\file\\TestData.xlsx");
		wb.write(fos);
		wb.close();
		System.out.println("done");
	}

}
