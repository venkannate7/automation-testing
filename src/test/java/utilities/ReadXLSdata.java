package utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Method;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.DataProvider;

public class ReadXLSdata {
	
	@DataProvider(name = "BVtestdata")
	public String[][] getData(Method m) throws EncryptedDocumentException, IOException {
	    String excelSheetName = m.getName(); // here "Methom m" idendifing sheet name were class anme both are same

	    File f = new File(System.getProperty("user.dir") + "/src/test/resources/testdata/TestData.xlsx");
	    FileInputStream fis = new FileInputStream(f);
	    Workbook wb = WorkbookFactory.create(fis);
	    Sheet sheet = wb.getSheet(excelSheetName);

	    int totalRows = sheet.getLastRowNum();
	    Row rowCells = sheet.getRow(0);
	    int totalCols = rowCells.getLastCellNum();

	    DataFormatter formatter = new DataFormatter();
	    String[][] testData = new String[totalRows][totalCols];

	    for (int i = 1; i <= totalRows; i++) {
	        for (int j = 0; j < totalCols; j++) {
	            testData[i - 1][j] = formatter.formatCellValue(sheet.getRow(i).getCell(j));
	        }
	    }

	    return testData;
	}

}
