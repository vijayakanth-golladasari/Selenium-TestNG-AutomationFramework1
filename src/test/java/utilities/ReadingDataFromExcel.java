package utilities;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ReadingDataFromExcel {

    // Method to read data from a given Excel file and sheet
    public static String[][] readExcel(String sheetName) {
        String filePath = System.getProperty("user.dir") + "\\src\\test\\resources\\ExcelData.xlsx";
        List<String[]> dataList = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream(new File(filePath));
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);

            // Loop through rows
            for (Row row : sheet) {
                List<String> cellValues = new ArrayList<>();

                // Loop through cells in each row
                for (Cell cell : row) {
                    switch (cell.getCellType()) {
                        case STRING:
                            cellValues.add(cell.getStringCellValue());
                            break;
                        case NUMERIC:
                            cellValues.add(String.valueOf(cell.getNumericCellValue()));
                            break;
                        case BOOLEAN:
                            cellValues.add(String.valueOf(cell.getBooleanCellValue()));
                            break;
                        default:
                            cellValues.add("");
                    }
                }
                dataList.add(cellValues.toArray(new String[0]));
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        // Convert List<String[]> to String[][]
        return dataList.toArray(new String[0][0]);
    }
    public static void main(String[]args) {
    	readExcel("Sheet1");
    }
}