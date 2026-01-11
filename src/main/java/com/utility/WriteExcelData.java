package com.utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class WriteExcelData {
	
	public static void writeData() {
		try {
		File file = new File("C\\Users\\gauth\\Documents\\DataDriven_IPT.xlsx");
		FileInputStream fileInput = new FileInputStream(file);
		Workbook book = new XSSFWorkbook(fileInput);
		book.createSheet("Sheet333").createRow(0).createCell(0).setCellValue("Gowtham");
		FileOutputStream fileOutput = new FileOutputStream(file);
		book.write(fileOutput);
		book.close();
		System.out.println("sucess");
		
		
		
		
		}catch(Exception e) {
			e.getStackTrace();
		}
	}


public static void main(String[] args) {
	writeData();
}
}
