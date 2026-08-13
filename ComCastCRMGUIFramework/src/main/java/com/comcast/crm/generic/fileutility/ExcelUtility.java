package com.comcast.crm.generic.fileutility;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
	public String getDataFromExcel(String sheetName,int rowNum,int celNum) throws Throwable {
		FileInputStream fis1 =new FileInputStream("./testdata/testScriptData.xlsx");
		Workbook wb= WorkbookFactory.create(fis1);
		String data = wb.getSheet(sheetName).getRow(rowNum).getCell(celNum).getStringCellValue();
		wb.close();
		return data;
		
	}
	public int getRowCount(String sheetName) throws Throwable, IOException {
		FileInputStream fis1 =new FileInputStream("./testdata/testScriptData.xlsx");
		Workbook wb= WorkbookFactory.create(fis1);
		int rowCount = wb.getSheet(sheetName).getLastRowNum();
		wb.close();
		return rowCount;
	}
	public void setDataFromExcel(String sheetName,int rowNum,int celNum) throws Throwable {
		FileInputStream fis1 =new FileInputStream("./testdata/testScriptData.xlsx");
		Workbook wb= WorkbookFactory.create(fis1);
		wb.getSheet(sheetName).getRow(rowNum).createCell(celNum);
		
		FileOutputStream fos= new FileOutputStream("./testdata/testScriptData.xlsx");
		wb.write(fos);
		wb.close();
	}
}

	

