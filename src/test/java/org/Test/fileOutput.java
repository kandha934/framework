package org.Test;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class fileOutput {

	public static void main(String[] args) throws IOException, NullPointerException{	
		File f= new File("D:\\FRMEWORK\\FrameWorkTest\\file\\fileTest.xlsx");
		FileOutputStream fo= new FileOutputStream(f);
		XSSFWorkbook w= new XSSFWorkbook();
		XSSFSheet sheet = w.createSheet("input");
		XSSFRow row = sheet.createRow(0);
		XSSFCell cell = row.createCell(0);
		cell.setCellValue("java");	
		
		w.write(fo);
		System.out.println("Done");
	}
}
