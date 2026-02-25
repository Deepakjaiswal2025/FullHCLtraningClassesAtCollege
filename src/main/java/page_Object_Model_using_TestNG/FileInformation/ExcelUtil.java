package page_Object_Model_using_TestNG.FileInformation;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Sheet;
public class ExcelUtil {
	static Workbook workbook;
	static Sheet sheet;
	static DataFormatter formatter = new DataFormatter();
	
	public static void LoadExcel(String filePath, String sheetName) {
		try
		{
			FileInputStream fis = new FileInputStream(filePath);
			workbook = WorkbookFactory.create(fis);
			sheet = workbook.getSheet(sheetName);
			
			
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public static int  getRowCount() {
		return sheet.getLastRowNum();
	}
	
	public static String getCellData(int row, int col) {
		Cell cell = sheet.getRow(row).getCell(col);
		return formatter.formatCellValue(cell);
	}
	
	public static void closeExcel() {
		try {
			workbook.close();
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	

}
