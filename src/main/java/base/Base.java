package base;

import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import utility.ReadDataFromProperties;

public class Base {

	public static WebDriver driver;
    public static Properties prop;

    @BeforeSuite
    public void preCondition() throws IOException, InterruptedException {

		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		String url = ReadDataFromProperties.readproperty("url");
		driver.get(url);
	
	}
   
    @AfterSuite
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
