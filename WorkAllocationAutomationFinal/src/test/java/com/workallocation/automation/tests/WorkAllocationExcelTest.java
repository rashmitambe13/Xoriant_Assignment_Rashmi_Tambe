package com.workallocation.automation.tests;

import java.io.IOException;
import java.util.*;
import org.testng.annotations.Test;
import com.workallocation.automation.base.BaseTest;
import com.workallocation.automation.utils.ExcelUtil;

public class WorkAllocationExcelTest extends BaseTest {

    @Test
    public void validateWorkAllocation() throws IOException {
        System.out.println("\n===== Work Allocation Test Started =====");

        String inputFile = "data/WorkAllocationData.xlsx";
        String outputFile = "data/WorkAllocationData.xlsx";

        List<Map<String, String>> dataList = ExcelUtil.readExcel(inputFile);
        List<Map<String, String>> resultList = new ArrayList<>();

        for (Map<String, String> row : dataList) {
            String empName = row.getOrDefault("Employee", "Unknown");
            double workAllocation = Double.parseDouble(row.get("Work Allocation"));
            String result;

            if (workAllocation == 100) {
                result = "Properly Utilized";
            } else if (workAllocation > 100) {
                result = "Over Utilized";
            } else {
                result = "Under Utilized";
            }

            row.put("Expected Result", result);
            resultList.add(row);

            System.out.println("Employee: " + empName +
                    " | Work Allocation: " + workAllocation +
                    " | Result: " + result);
        }

        ExcelUtil.writeResult(inputFile, outputFile, resultList);

        System.out.println("===== Work Allocation Test Completed =====\n");
    }
}
