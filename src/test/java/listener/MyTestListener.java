package listener;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class MyTestListener implements ITestListener {

	private static ExtentReports extent;
	private static ExtentTest test;
	private static WebDriver driver;

	@Override
	public void onStart(ITestContext context) {
		// Initialize ExtentReports
		ExtentSparkReporter htmlReporter = new ExtentSparkReporter(
				System.getProperty("user.dir") + "/reports//ExtentReport.html");
		htmlReporter.config().setDocumentTitle("Automation Report");
		htmlReporter.config().setReportName("Functional testing");
		htmlReporter.config().setTheme(Theme.DARK);
		extent = new ExtentReports();
		extent.attachReporter(htmlReporter);
		extent.setSystemInfo("Tester name", "Vijaykanth");
		extent.setSystemInfo("os", "windows");
		extent.setSystemInfo("Browser name", "chrome");
		System.out.println("Test Suite Started: " + context.getName());
	}

	@Override
	public void onTestStart(ITestResult result) {
		test = extent.createTest(result.getMethod().getMethodName());
		test.info("Test Started: " + result.getName());
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		test.log(Status.PASS, "Test case Passed is: " + result.getName());
	}

	@Override
	public void onTestFailure(ITestResult result) {
		test.log(Status.FAIL, "Test case Failed is: " + result.getName());
		test.log(Status.FAIL, result.getThrowable()); // log exception details
		// Capture screenshot
		if (driver != null) {
			try {
				File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
				String destPath = "test-output/screenshots/" + result.getName() + ".png";
				Files.createDirectories(Paths.get("screenshots/screenshots"));
				Files.copy(srcFile.toPath(), Paths.get(destPath));

				// Attach screenshot to Extent report
				test.addScreenCaptureFromPath(destPath);
			} catch (IOException e) {
				test.warning("Failed to capture screenshot: " + e.getMessage());
			}
		}
	}

	
	@Override
	public void onTestSkipped(ITestResult result) {
		test.log(Status.SKIP, "Test case Skipped is: " + result.getName());
	}

	@Override
	public void onFinish(ITestContext context) {
		extent.flush(); // write everything to the report
		System.out.println("Test Suite Finished: " + context.getName());
	}

	// Optional: implement other methods if needed
	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
	}
}