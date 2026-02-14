package utils;

import java.io.FileInputStream;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
 
public class ExcelReader {
 
    static String path = "C:\\Users\\Utkarsh.Bhadauria\\Downloads\\BookingAutomationFramework\\src\\test\\resources\\testdata.xlsx"; // <-- Excel path
 
    public static String getCellData(String sheetName, int rowNum, int colNum) {
 
        try {
            FileInputStream fis = new FileInputStream(path);
            Workbook wb = new XSSFWorkbook(fis);
            
            Sheet sheet = wb.getSheet(sheetName);
 
            Row row = sheet.getRow(rowNum);
            Cell cell = row.getCell(colNum);
 
            String data =cell.toString();
            wb.close();
            fis.close();
            return data;
 
        } catch (Exception e) {
            System.out.println("Excel read error: " + e);
            return null;
        }
    }
}