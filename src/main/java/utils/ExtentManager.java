package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    public static ExtentReports extent;

    public static ExtentReports getReportInstance() {

        if(extent == null) {

            String path = System.getProperty("user.dir")
                    + "/test-output/ExtentReport.html";

            ExtentSparkReporter reporter =
                    new ExtentSparkReporter(path);

            reporter.config().setReportName("Falcon Automation Report");

            reporter.config().setDocumentTitle("Automation Results");

            extent = new ExtentReports();

            extent.attachReporter(reporter);

            extent.setSystemInfo("Tester", "RK");
        }

        return extent;
    }
}