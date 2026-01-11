package com.utility;

import java.io.File;
import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadExcelData {
	
	public static String getParticularData(int rowValue, int cellValue) {
		
		/*try {
		File file = new File("C:\\Users\\gauth\\Documents\\DataDriven_IPT.xlsx");
		Workbook book = new XSSFWorkbook(file);
		Sheet sheet = book.getSheetAt(0);
		int lastRowNO = sheet.getLastRowNum();
		System.out.println("Rows ="+lastRowNO);
		short lastCellNo = sheet.getRow(0).getLastCellNum();
		System.out.println("Columns="+lastCellNo);
		for (int i = 1; i < lastRowNO; i++) {
			Row row = sheet.getRow(i);
			for (int j = 0; j < lastCellNo; j++) {
				Cell cell = row.getCell(j);
				DataFormatter dataFormat = new DataFormatter();
				String data = dataFormat.formatCellValue(cell);
				System.out.println(data);
			} 
		}		
	}catch(Exception e) {
		Assert.fail("ERROR OCCURED : GETTING DATA FROM EXCEL");
	}

	}
	public static void main(String[] args) {
		getParticularData();
	}*/
		String data = null ;
		try {
		File file = new File("C:\\Users\\gauth\\Documents\\DataDriven_IPT.xlsx");
		FileInputStream fileInput = new FileInputStream(file);
		Workbook book = new XSSFWorkbook(fileInput);
		Sheet sheet = book.getSheetAt(0);
		Row row = sheet.getRow(rowValue);
		Cell cell = row.getCell(cellValue);
		DataFormatter dataFormat = new DataFormatter();
		data = dataFormat.formatCellValue(cell);
		} catch(Exception e) {
			e.getStackTrace();
		}
		
		return data;		
}
}
