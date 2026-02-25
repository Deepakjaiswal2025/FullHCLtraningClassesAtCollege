package page_Object_Model;


import java.io.FileInputStream;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Sheet;

public class DataFromeExcel {
	
	
	 static Workbook workbook;
	    static Sheet sheet;

	    public static void loadExcel(String path, String sheetName) {
	        try {
	            FileInputStream file = new FileInputStream(path);
	            workbook = new XSSFWorkbook(file);
	            sheet = workbook.getSheet(sheetName);
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    public static int getRowCount() {
	        return sheet.getLastRowNum();
	    }

	    public static String getCellData(int row, int col) {
	        DataFormatter formatter = new DataFormatter();
	        return formatter.formatCellValue(sheet.getRow(row).getCell(col));
	    }

}
