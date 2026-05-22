package com.ecommerce.utils;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;

/**
 * ExcelUtils helps us read test data from an Excel file (Data-Driven Testing).
 * Instead of hardcoding credentials like "user123", we store them in Excel
 * and read them dynamically during the test execution.
 */
public class ExcelUtils {

    private static XSSFWorkbook workbook;
    private static XSSFSheet sheet;
    private static XSSFRow row;
    private static XSSFCell cell;

    /**
     * Set the path to the Excel file and open the specific sheet.
     *
     * @param path      The file path to the Excel sheet
     * @param sheetName The name of the sheet inside the Excel file
     */
    public static void setExcelFile(String path, String sheetName) {
        try {
            FileInputStream excelFile = new FileInputStream(path);
            workbook = new XSSFWorkbook(excelFile);
            sheet = workbook.getSheet(sheetName);
        } catch (IOException e) {
            System.err.println("Error reading Excel file: " + e.getMessage());
        }
    }

    /**
     * Gets data from a specific cell using Row and Column numbers.
     * DataFormatter ensures we read the cell value as a String regardless of its original type.
     *
     * @param rowNum The row index (starts at 0)
     * @param colNum The column index (starts at 0)
     * @return String value of the cell data
     */
    public static String getCellData(int rowNum, int colNum) {
        try {
            cell = sheet.getRow(rowNum).getCell(colNum);
            DataFormatter formatter = new DataFormatter();
            return formatter.formatCellValue(cell);
        } catch (Exception e) {
            return ""; // Return empty string if cell is empty or doesn't exist
        }
    }

    /**
     * Gets the total number of rows with data in the Excel sheet.
     *
     * @return number of rows
     */
    public static int getRowCount() {
        return sheet.getLastRowNum();
    }

    /**
     * Gets the total number of columns in the first row.
     *
     * @return number of columns
     */
    public static int getColCount() {
        row = sheet.getRow(0);
        if (row == null) return 0;
        return row.getLastCellNum();
    }

    /**
     * Helper method to read all data from the sheet into a 2D Array.
     * This is highly useful for TestNG's @DataProvider.
     *
     * @return 2D String Array with Excel data (excluding header)
     */
    public static Object[][] getSheetData() {
        int rows = getRowCount();
        int cols = getColCount();

        // We skip the first row (index 0) assuming it's the header.
        Object[][] data = new Object[rows][cols];

        for (int i = 1; i <= rows; i++) {
            for (int j = 0; j < cols; j++) {
                data[i-1][j] = getCellData(i, j);
            }
        }

        return data;
    }
}
