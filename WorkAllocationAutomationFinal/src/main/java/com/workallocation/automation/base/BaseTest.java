package com.workallocation.automation.base;



import java.io.IOException;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import com.workallocation.automation.utils.ExcelUtil;
// import org.openqa.selenium.WebDriver;
// import org.openqa.selenium.chrome.ChromeDriver;

public class BaseTest {

    // protected WebDriver driver;
    protected ExcelUtil excelUtil;

    @BeforeClass
    public void setUp() throws IOException {
        System.out.println("===== Test Setup Started =====");

        // === Initialize ExcelUtil ===
        String excelPath = "data/WorkAllocationData.xlsx";
        excelUtil = new ExcelUtil(excelPath);
        System.out.println("Excel file loaded successfully: " + excelPath);

        // === Browser initialization (commented out) ===
        // System.setProperty("webdriver.chrome.driver", "drivers/chromedriver.exe");
        // driver = new ChromeDriver();
        // driver.manage().window().maximize();
        // driver.get("https://example.com");

        System.out.println("===== Setup Completed =====");
    }

    @AfterClass
    public void tearDown() {
        System.out.println("===== Test Execution Finished =====");

        // Excel file already saved in test — no need to close again
        // if (excelUtil != null) {
        //     excelUtil.saveAndClose();
        // }

        // if (driver != null) {
        //     driver.quit();
        // }

        System.out.println("===== Test Cleanup Completed =====");
    }
}
