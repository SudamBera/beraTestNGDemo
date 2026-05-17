package com.dataprovider;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Iterator;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;

public class DataprovidersDemo {
	@DataProvider(name = "Pincode Data")
	public String[][] pincodeData() {
		String[][] pincodes = { { "411014" }, { "411015" }, { "411016" }, { "411017" }, { "425018" }, { "411019" } };
		return pincodes;
	}

	public static void readExcelSheet() throws IOException {
		FileInputStream fis = new FileInputStream("C:/Chhutu/pincodeDataSheet.xlsx");

		XSSFWorkbook book = new XSSFWorkbook(fis);
		XSSFSheet sheet = book.getSheet("pincodes");
		for (int i = 1; i < sheet.getLastRowNum(); i++) {
			XSSFRow row = sheet.getRow(i);
			for (int j = 1; j < row.getLastCellNum(); j++) {
				XSSFCell cell = row.getCell(j);
				String data = cell.getStringCellValue();
				System.out.print(data + "\t");

			}
			System.out.println();	
		}
	}

	public static void main(String[] args) throws IOException {
		readExcelSheet();
	}

}