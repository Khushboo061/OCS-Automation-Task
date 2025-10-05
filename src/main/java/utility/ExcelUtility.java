package utility;

import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {

	private XSSFSheet sheet;
	private XSSFWorkbook workbook;

    public ExcelUtility(String filePath, String sheetName) {
        try {
            FileInputStream file = new FileInputStream(filePath);
            workbook = new XSSFWorkbook(file);
            sheet = workbook.getSheet("Sheet1");
        } catch (Exception e) {
            System.out.println("Error loading Excel file: " + e.getMessage());
        }
    }

    // Get data by row and column index
    public String getData(int row, int col) {
        return sheet.getRow(row).getCell(col).toString().trim();
    }
}
