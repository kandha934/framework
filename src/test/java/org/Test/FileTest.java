package org.Test;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class FileTest {

	public static void main(String[] args) throws IOException {
		File f= new File("D:\\FRMEWORK\\FrameWorkTest\\file\\fileTest.xlsx");
		FileInputStream fin = new FileInputStream(f);
		XSSFWorkbook fw= new XSSFWorkbook(fin);
		XSSFSheet sheet = fw.getSheet("input");
//		System.out.println(sheet);
		XSSFRow row = sheet.getRow(1);
		Cell c= row.getCell(0);
		
//		for(int j=0;j<sheet.getLastRowNum();j++) {
//			System.out.println(j);
//			System.out.println("-----------");
//			row=sheet.getRow(j);
//			for(int i=0;i<row.getLastCellNum();i++)
//			{
//				System.out.println(row.getCell(i));
//				
//			}
//			System.out.println("==========");
//		}
//		
	
//		System.out.println(c);
		
	}

}
