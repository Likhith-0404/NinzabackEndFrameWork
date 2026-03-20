package com.ninza.hrm.api.generic.fileutility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
	private FileInputStream fis;
	
	public String getDataFromExcelFile(String SheetName,int RowNum, int CellNum) throws EncryptedDocumentException, IOException {
		fis= new FileInputStream("./src/test/resources/testScriptData.xlsx");
		// to convert from high level to low level(user readable to binary)
		Workbook wb= WorkbookFactory.create(fis);
		String data = wb.getSheet(SheetName).getRow(RowNum).getCell(CellNum).toString();
		return data;
	}
	
	public int getRowcount(String sheetName) throws EncryptedDocumentException, IOException 
	{
		fis= new FileInputStream("./src/test/resources/testScriptData.xlsx");
		Workbook wb= WorkbookFactory.create(fis);
		int rowcount = wb.getSheet(sheetName).getLastRowNum();
		return rowcount;
	}
	
	public int getcolumnCount(String sheetName,int row) throws EncryptedDocumentException, IOException 
	{
		fis= new FileInputStream("./src/test/resources/testScriptData.xlsx");
		Workbook wb= WorkbookFactory.create(fis);
		 int colCount = wb.getSheet(sheetName).getRow(row).getLastCellNum();
		return colCount;
	}
	
	public void setDataInToExcel(String SheetName,int RowNum, int CellNum, String data) throws Throwable {
		fis= new FileInputStream("./src/test/resources/testScriptData.xlsx");
		Workbook wb= WorkbookFactory.create(fis);
		wb.getSheet(SheetName).getRow(RowNum).createCell(CellNum);// to write
		
		FileOutputStream fos= new FileOutputStream("./src/test/resources/testScriptData.xlsx");
		//to convert from low level to high level(from binary to user readable format)
		wb.write(fos);// to save
		wb.close();// to close excel or else excel will get crashed.
				
		
	}
}
