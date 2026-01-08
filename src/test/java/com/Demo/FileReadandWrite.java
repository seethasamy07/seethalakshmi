package com.Demo;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class FileReadandWrite {
	public static Workbook wk;
	public static Sheet sheet;
	public static Row row;
	public static Cell cell;
	public static CellType celltype;
	public static Workbook loadWorkbook(String filepath) throws IOException {
	    FileInputStream fis = new FileInputStream(new File(filepath));
	    return new XSSFWorkbook(fis);  
	}
public static void main(String[] args) throws IOException {
//	 wk=loadWorkbook("C:\\Users\\DELL\\Desktop\\test.xlsx");
//     sheet= wk.getSheet("Sheet1");
//     row=sheet.getRow(4);										
//     cell=row.getCell(2);
//    celltype=cell.getCellType();
//    System.out.println(cell);
//    System.out.println(celltype);
//	---------------------------------- Read one Cell ------------------------
//	wk=loadWorkbook("C:\\Users\\DELL\\Desktop\\test.xlsx");	
//	sheet=wk.getSheet("Sheet1");
//	int noofrow=sheet.getPhysicalNumberOfRows();
//	for(int i=0;i<noofrow;i++) {
//		row=sheet.getRow(i);
//		int noofcell=row.getPhysicalNumberOfCells();
//		for(int j=0;j<noofcell;j++) {
//			cell=row.getCell(j);
//			celltype=cell.getCellType();
//			System.out.println(cell);
//			System.out.println(celltype);
//		}
//	}
//	--------------------------------------Read complete table------------------------
//	wk=loadWorkbook("C:\\Users\\DELL\\Desktop\\test.xlsx");
//	sheet=wk.getSheet("Sheet1");
//	int noofrow=sheet.getPhysicalNumberOfRows();
//	for(int i=0;i<noofrow;i++) {
//		row=sheet.getRow(i);
//		int noofcell=row.getPhysicalNumberOfCells();
//		for(int j=0;j<noofcell;j++) {
//			cell=row.getCell(j);
//			celltype=cell.getCellType();
//			if(celltype==CellType.STRING) {
//				String stringCellValue = cell.getStringCellValue();
//				System.out.println(stringCellValue);
//			}
//			else if(celltype==CellType.NUMERIC){
//			DateUtil.isCellDateFormatted(cell);
//			Date dateCellValue = cell.getDateCellValue();
//			SimpleDateFormat sdf=new SimpleDateFormat("dd-MMM-yyyy");
//			String format = sdf.format(dateCellValue);
//			System.out.println(format);
//			}
//			else {
//				double numericCellValue = cell.getNumericCellValue();
//				int numbervalue = (int) numericCellValue;
//				System.out.println(numbervalue);
//			}
//		}
//	}
//------------------Read complete table and store values to relevant data type---------------------------	
//List<List<String>>data=Arrays.asList(
//		Arrays.asList("Name","ID","Sex","Age","Date"),
//		Arrays.asList("Seetha","123","F","30","27.11.25"),
//		Arrays.asList("Vengatasamy","234","M","40","27.11.25"),
//		Arrays.asList("Girija","345","F","9","27.11.25"),
//		Arrays.asList("Mithulan","567","M","1","27.11.25"),
//		Arrays.asList("Malarvizhl","678","F","58","27.11.25")
//		);
//    String filepath=("C:\\Users\\DELL\\Desktop\\test.xlsx");
//	wk=loadWorkbook(filepath);
//	sheet=wk.createSheet("Family");
//	for(int i=0;i<data.size();i++) {
//		row=sheet.createRow(i);
//		for(int j=0;j<data.get(i).size();j++) {
//			cell=row.createCell(j);
//			cell.setCellValue(data.get(i).get(j));
//		}
//	}
//	FileOutputStream fileout = new FileOutputStream(filepath);
//	wk.write(fileout);
//  fileout.close();
//-------------------------------Write the Excel--------------------------------------------------
	
}
}
