package com.ecommerce;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;

public class CreateExcel {
    public static void main(String[] args) throws Exception {
        XSSFWorkbook workbook = new XSSFWorkbook();
        XSSFSheet sheet = workbook.createSheet("LoginData");

        // Header Row
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("Username");
        header.createCell(1).setCellValue("Password");
        header.createCell(2).setCellValue("ExpectedError");

        // Invalid Login 1
        Row row1 = sheet.createRow(1);
        row1.createCell(0).setCellValue("locked_out_user");
        row1.createCell(1).setCellValue("secret_sauce");
        row1.createCell(2).setCellValue("Epic sadface: Sorry, this user has been locked out.");

        // Invalid Login 2
        Row row2 = sheet.createRow(2);
        row2.createCell(0).setCellValue("invalid_user");
        row2.createCell(1).setCellValue("invalid_pass");
        row2.createCell(2).setCellValue("Epic sadface: Username and password do not match any user in this service");

        // Empty Password
        Row row3 = sheet.createRow(3);
        row3.createCell(0).setCellValue("standard_user");
        row3.createCell(1).setCellValue("");
        row3.createCell(2).setCellValue("Epic sadface: Password is required");

        FileOutputStream out = new FileOutputStream("src/test/resources/testdata/TestData.xlsx");
        workbook.write(out);
        out.close();
        System.out.println("Excel generated successfully.");
    }
}
