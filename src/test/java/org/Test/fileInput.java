package org.Test;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.constant.Constable;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class fileInput {

	public static void main(String[] args) throws InvalidFormatException, IOException ,NullPointerException{
		 File f=new File("D:\\FRMEWORK\\FrameWorkTest\\file\\fileTest.xlsx");
		 FileInputStream fin = new FileInputStream(f);
		 XSSFWorkbook w = new XSSFWorkbook(fin);
		 XSSFSheet sheet = w.getSheet("input");
		 int rows = sheet.getPhysicalNumberOfRows();
		 
		 for(int i=0; i<sheet.getPhysicalNumberOfRows();i++) {
			 XSSFRow row = sheet.getRow(i);
			 System.out.println(i);
			 System.out.println("------------------------");
		 for(int j=0; j<row.getPhysicalNumberOfCells();j++) {
			 XSSFCell cell = row.getCell(j);
			  CellType cellType = cell.getCellType();
			  String value=""; 
			  
			  switch(cellType) {
			  case NUMERIC:
				  if(DateUtil.isCellDateFormatted(cell)) {
					  Date date = cell.getDateCellValue();
					  SimpleDateFormat sim=new SimpleDateFormat("mm-dd-yyyy");
					  String format = sim.format(date);
					  System.out.println("Date:"+date);
					  System.out.println("Date Format:"+format);
				  }
				  break;
			  case STRING:
				  String string = cell.getStringCellValue();
				  System.out.println("String:"+string);
				  break;
			  case BOOLEAN:
				  boolean booleanCellValue = cell.getBooleanCellValue();
				  System.out.println("BOOLEAN:"+booleanCellValue);
				  break;
			  }
			 }  
			System.out.println("======================");  
		 }
			w.close();
		 }
	}


