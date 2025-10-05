package listners;

import java.io.File;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import base.Base;


public class Listners extends Base implements ITestListener{
	
	 public static ExtentSparkReporter spark;
	    public static ExtentReports report;
	    public static ExtentTest test;

	    @Override
	    public void onStart(ITestContext context) {
	    	
	    	System.out.println(">>> Listener onStart triggered <<<");
	    	spark = new ExtentSparkReporter("test-output/SampleReport.html");

	        spark.config().setDocumentTitle("Test Report");
	        spark.config().setReportName("Khushboo Automation Report");
	        spark.config().setTheme(Theme.STANDARD);

	        report = new ExtentReports();
	        report.setSystemInfo("Browser", "Chrome");
	        report.setSystemInfo("OS", "Windows-11");

	        report.attachReporter(spark);
	    }

	    @Override
	    public void onTestStart(ITestResult result) {
	        String name = result.getMethod().getMethodName();
	        test = report.createTest(name);
	        Reporter.log("Test started: " + name);
	    }

	    @Override
	    public void onTestSuccess(ITestResult result) {
	        String name = result.getMethod().getMethodName();
	        test.log(Status.PASS, name + " passed successfully");
	    }
	    
	    @Override
	    public void onTestFailure(ITestResult result) {
	        String name = result.getMethod().getMethodName();
	        test.log(Status.FAIL, name + " failed");

	        // log exception
	        test.log(Status.FAIL, result.getThrowable());

	        try {
	            TakesScreenshot ts = (TakesScreenshot) Base.driver;
	            File src = ts.getScreenshotAs(OutputType.FILE);
	            String path = System.getProperty("user.dir") + "/screenshots/" + name + ".png";
	            
	            FileUtils.copyFile(src, new File(path)); // requires commons-io dependency

	            test.addScreenCaptureFromPath(path, name); // link screenshot in Extent report
	        } catch (Exception e) {
	            test.log(Status.WARNING, "Screenshot capture failed: " + e.getMessage());
	        }
	    }

	    @Override
	    public void onTestSkipped(ITestResult result) {
	        String name = result.getMethod().getMethodName();
	        test.log(Status.SKIP, name + " was skipped");
	    }

	    @Override
	    public void onFinish(ITestContext context) {
	    	System.out.println(">>> Listener onFinish triggered <<<");
	    	if (report != null) {
	            report.flush();
	        }
	    }

}
