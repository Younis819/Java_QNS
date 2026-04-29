package day1;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class FileReadDemo {

	public static FileInputStream fi;
	public static XSSFWorkbook workbook;
	public static XSSFSheet sheet;
	public static XSSFRow row;
	public static XSSFCell cell;
	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		
		String path = ".\\testData\\DataFile1.xlsx";
		String sheetName = "sheet1";
		fi =new FileInputStream(path);
		workbook=new XSSFWorkbook(fi);
		sheet=workbook.getSheet(sheetName);
		row=sheet.getRow(0);
		cell=row.getCell(0);
		DataFormatter formatter= new DataFormatter();
		String data=formatter.formatCellValue(cell);
		workbook.close();
		fi.close();
		System.out.println(data);
	}

}
