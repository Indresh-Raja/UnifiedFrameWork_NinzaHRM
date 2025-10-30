package com.ninza.hrm.genericUtility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelSheetUtility {
	public String getDataFromExcelSheet(String sheet, int row, int cell)
			throws EncryptedDocumentException, IOException {

		FileInputStream fis = new FileInputStream("C:\\Users\\Admin\\Desktop\\Java\\UnifiedFrameWork\\Data\\NinzaHrm.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		String data = wb.getSheet(sheet).getRow(row).getCell(cell).getStringCellValue();
		return data;
	}

	public int getLastRow(String sheet) throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream("C:\\Users\\Admin\\Desktop\\Java\\UnifiedFrameWork\\Data\\NinzaHrm.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		int lastrow = wb.getSheet(sheet).getLastRowNum();
		return lastrow;

	}

	public int getLastCell(String sheet, int row) throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream(
				"C:\\Users\\Admin\\Desktop\\Java\\UnifiedFrameWork\\Data\\NinzaHrm.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		int lastcell = wb.getSheet(sheet).getRow(row).getLastCellNum();
		return lastcell;

	}

	public void setDataInToExcelSheet(String sheet, int row, int cell, String cellvalue)
			throws EncryptedDocumentException, IOException {
		String filePath = "C:\\Users\\Admin\\Desktop\\Java\\UnifiedFrameWork\\Data\\NinzaHrm.xlsx";
		try (FileInputStream fis = new FileInputStream(filePath);
				Workbook wb = WorkbookFactory.create(fis);
				FileOutputStream fos = new FileOutputStream(filePath)) {
			Sheet sheet1 = wb.getSheet(sheet);
			if (sheet1 == null) {
				sheet1 = wb.createSheet(sheet);
			}
			Row row1 = sheet1.getRow(row);
			if (row1 == null) {
				row1 = sheet1.createRow(row);
			}
			Cell cell1 = row1.createCell(cell);
			cell1.setCellValue(cellvalue);
			wb.write(fos);
		} catch (IOException e) {

			e.printStackTrace();
		}

	}

	public Object[][] readMultipleDataFromExcel(String sheet, int row, int cell)
			throws EncryptedDocumentException, IOException {
		Object[][] ary = new Object[row][cell];
		FileInputStream fis = new FileInputStream(
				"C:\\Users\\Admin\\Desktop\\Java\\UnifiedFrameWork\\Data\\NinzaHrm.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet esheet = wb.getSheet(sheet);
		// int lastrow = esheet.getLastRowNum();
		// int lastcell = esheet.getRow(lastrow).getLastCellNum();
		int i = 1;
		int j = 0;
		for (; i < row; i++) {
			Row erow = esheet.getRow(row);
			for (; j < cell; j++) {
				ary[i][j] = erow.getCell(j).getStringCellValue();
			}
		}

		return ary;

	}
}
