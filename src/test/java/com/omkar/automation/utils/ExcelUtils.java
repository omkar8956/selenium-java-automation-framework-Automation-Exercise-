package com.omkar.automation.utils;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtils {

    private static final String FILE_PATH =
            "src/test/resources/testdata/LoginTestData.xlsx";

    public static Object[][] getExcelData(String sheetName) {

        try (FileInputStream file = new FileInputStream(FILE_PATH);
             Workbook workbook = WorkbookFactory.create(file)) {

            Sheet sheet = workbook.getSheet(sheetName);

            int rowCount = sheet.getPhysicalNumberOfRows();
            int columnCount = sheet.getRow(0).getLastCellNum();

            Object[][] data = new Object[rowCount - 1][columnCount];

            DataFormatter formatter = new DataFormatter();

            for (int i = 1; i < rowCount; i++) {

                Row row = sheet.getRow(i);

                for (int j = 0; j < columnCount; j++) {

                    data[i - 1][j] =
                            formatter.formatCellValue(
                                    row.getCell(j)
                            );
                }
            }

            return data;

        } catch (IOException e) {

            throw new RuntimeException(
                    "Unable to read Excel test data: " + e.getMessage(),
                    e
            );
        }
    }
}