package util;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    private static ExtentReports extent;

    public static ExtentReports getInstance() {

        if (extent == null) {

            String path = "Reports/API_Report_" + 
                    System.currentTimeMillis() + ".html";

            ExtentSparkReporter spark = new ExtentSparkReporter(path);
            spark.config().setReportName("API Automation Report");
            spark.config().setDocumentTitle("Execution Results");

            extent = new ExtentReports();
            extent.attachReporter(spark);
            extent.setSystemInfo("Framework", "RestAssured");
            extent.setSystemInfo("Environment", "QA");
        }

        return extent;
    }
}
