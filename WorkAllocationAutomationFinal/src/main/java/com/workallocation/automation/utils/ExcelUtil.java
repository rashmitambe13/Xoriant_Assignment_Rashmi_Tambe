package com.workallocation.automation.utils;

import java.io.*;
import java.util.*;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtil {

    private Workbook workbook;

    public ExcelUtil(String filePath) throws IOException {
        try (FileInputStream fis = new FileInputStream(filePath)) {
            workbook = new XSSFWorkbook(fis);
        }
    }

    public static List<Map<String, String>> readExcel(String filePath) throws IOException {
        List<Map<String, String>> dataList = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheetAt(0);
            Row headerRow = sheet.getRow(0);

            int lastRowNum = sheet.getLastRowNum();
            int lastCellNum = headerRow.getLastCellNum();

            for (int i = 1; i <= lastRowNum; i++) {
                Row row = sheet.getRow(i);
                if (row == null) continue;

                Map<String, String> dataMap = new LinkedHashMap<>();
                for (int j = 0; j < lastCellNum; j++) {
                    Cell headerCell = headerRow.getCell(j);
                    Cell cell = row.getCell(j);

                    if (headerCell != null) {
                        String key = headerCell.getStringCellValue().trim();
                        String value = (cell == null) ? "" : cell.toString().trim();
                        dataMap.put(key, value);
                    }
                }
                dataList.add(dataMap);
            }
        }
        return dataList;
    }

    public static void writeResult(String inputFile, String outputFile, List<Map<String, String>> resultList) throws IOException {
        try (FileInputStream fis = new FileInputStream(inputFile);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheetAt(0);
            Row headerRow = sheet.getRow(0);
            int resultColIndex = -1;

            for (int i = 0; i < headerRow.getLastCellNum(); i++) {
                if (headerRow.getCell(i).getStringCellValue().equalsIgnoreCase("Expected Result")) {
                    resultColIndex = i;
                    break;
                }
            }

            if (resultColIndex == -1) {
                resultColIndex = headerRow.getLastCellNum();
                headerRow.createCell(resultColIndex).setCellValue("Expected Result");
            }

            for (int i = 0; i < resultList.size(); i++) {
                Row row = sheet.getRow(i + 1);
                if (row == null) row = sheet.createRow(i + 1);

                Map<String, String> data = resultList.get(i);
                Cell cell = row.getCell(resultColIndex);
                if (cell == null) cell = row.createCell(resultColIndex);

                String existingValue = cell.getStringCellValue();
                String newValue = data.get("Expected Result");

                if (existingValue != null && !existingValue.isEmpty()) {
                    System.err.println("⚠️ Expected Result already present for row " + (i + 1) + ": " + existingValue);
                } else {
                    cell.setCellValue(newValue);
                }
            }

            try (FileOutputStream fos = new FileOutputStream(outputFile)) {
                workbook.write(fos);
            }

            System.out.println("✅ Excel written successfully to: " + outputFile);
        }
    }
}
