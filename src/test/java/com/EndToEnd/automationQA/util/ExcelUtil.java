package com.EndToEnd.automationQA.util;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;

public class ExcelUtil {
    private XSSFWorkbook workbook;
    private XSSFSheet sheet;

    public ExcelUtil(String filePath, String sheetName) throws IOException {
        FileInputStream fis = new FileInputStream(filePath);
        workbook = new XSSFWorkbook(fis);
        sheet = workbook.getSheet(sheetName);
    }

    public String getCellData(int row, int col) {
        return sheet.getRow(row).getCell(col).getStringCellValue();
    }

    public int getRowCount()    { return sheet.getLastRowNum(); }
    public int getColumnCount() { return sheet.getRow(0).getLastCellNum(); }

    public Object[][] getAllData() {
        int rows = getRowCount();
        int cols = getColumnCount();
        Object[][] data = new Object[rows][cols];
        for (int i = 1; i <= rows; i++)
            for (int j = 0; j < cols; j++)
                data[i-1][j] = getCellData(i, j);
        return data;
    }
}
