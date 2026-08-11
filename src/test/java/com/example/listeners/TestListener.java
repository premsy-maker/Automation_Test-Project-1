package com.example.listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.example.tests.BaseTest;
import com.microsoft.playwright.Page;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.util.Base64;

public class TestListener implements ITestListener {
    private static ExtentReports extent = new ExtentReports();
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    @Override
    public void onStart(ITestContext context) {
        ExtentSparkReporter spark = new ExtentSparkReporter("target/ExtentReport.html");
        spark.config().setReportName("Playwright Test Automation Results");
        spark.config().setDocumentTitle("Test Execution Report");
        extent.attachReporter(spark);
    }

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest extentTest = extent.createTest(result.getMethod().getMethodName());
        test.set(extentTest);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.get().log(Status.PASS, "Test Passed Successfully");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        test.get().log(Status.FAIL, result.getThrowable());

        // Access the BaseTest instance to retrieve the Playwright Page
        Object testClass = result.getInstance();
        Page page = ((BaseTest) testClass).getPage();

        if (page != null) {
            // Capture screenshot as Base64 string and attach directly to the HTML report
            byte[] screenshot = page.screenshot(new Page.ScreenshotOptions().setFullPage(true));
            String base64Screenshot = Base64.getEncoder().encodeToString(screenshot);
            test.get().addScreenCaptureFromBase64String(base64Screenshot, "Failure Screenshot");
        }
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
    }
}