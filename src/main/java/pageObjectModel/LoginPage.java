package pageObjectModel;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


import logUtility.Log;
import utility.ExcelUtility;

public class LoginPage {

	WebDriver driver;

	private static final Logger log = LogManager.getLogger(LoginPage.class);

	// Constructor with PageFactory
	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// Locators
	@FindBy(id = "Email")
	public WebElement emailField;

	@FindBy(id = "Password")
	public WebElement passwordField;

	@FindBy(xpath = "//span[contains(text(),'Continue')]")
	public WebElement continueButton;
	
	@FindBy(xpath = "//p[normalize-space()='ai powered command center']")
	public WebElement DELPHICHAT;

	@FindBy(xpath = "//button[@aria-label='close drawer']")
	public WebElement closePopupBtn;

	// Actions
	public void enterEmail(String email) {
		emailField.sendKeys(email);
	}

	public void enterPassword(String password) {
		passwordField.sendKeys(password);
	}

	public void clickContinueButton() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(100));
		wait.until(ExpectedConditions.elementToBeClickable(continueButton));
		Thread.sleep(2000);
		continueButton.click();
		Thread.sleep(5000);
	}

	public String getEmailValue() {
		return emailField.getAttribute("value");
	}

	public String getPasswordValue() {
		return passwordField.getAttribute("value");
	}

	// Test method using Excel
	public void testLoginWithExcelData() throws Exception {
		ExcelUtility excel = new ExcelUtility(".//src//test//java//testData//OCSLogin.xlsx", "Sheet1");
		String Email = excel.getData(1, 0);
		String Password = excel.getData(1, 1);

		enterEmail(Email);
		enterPassword(Password);
		clickContinueButton();
		Log.info("Login completed successfully with valid email and password");
	}

	public void verifyDelhpiChatbot() {
        String expectedText = "ai powered command center";

        // Get actual text
        String actualText = DELPHICHAT.getText();

        // Assertion
        Assert.assertEquals(actualText, expectedText,
                "Expected Text: " + expectedText + " | Actual Text: " + actualText);

        Log.info("Expected Text: " + expectedText);
        Log.info( "Actual Text: " + actualText);
    }
	
	
	public void closePopup() {
	    try {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	        // Wait until the button is visible
	        wait.until(ExpectedConditions.visibilityOf(closePopupBtn));

	        // Click with JS to avoid interception
	        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", closePopupBtn);

	        Log.info("✅ Popup closed using click.");
	    } catch (Exception e) {
	        Log.info("❌ Popup close failed: " + e.getMessage());
	    }
	    Log.info("Close Delphi chatbot");
	}
}
