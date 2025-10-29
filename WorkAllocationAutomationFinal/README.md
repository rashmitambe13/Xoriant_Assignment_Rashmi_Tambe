# WorkAllocationAutomationFramework_NoLog4j

Simple Java 17 + Maven project that reads WorkAllocationData.xlsx, calculates utilization category, prints results to console, and writes a new Excel file WorkAllocationResult.xlsx.

## How to run

1. Import into IntelliJ/Eclipse as Maven project.
2. Ensure Java 17 is configured.
3. Run:
```
mvn clean test
```

Results will be written to `data/WorkAllocationResult.xlsx`.
