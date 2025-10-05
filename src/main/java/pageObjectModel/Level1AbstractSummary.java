package pageObjectModel;

import java.time.Duration;
import java.util.NoSuchElementException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import logUtility.Log;

public class Level1AbstractSummary {
	
	private static final Logger log = LogManager.getLogger(LoginPage.class);
	
	WebDriver driver;
    WebDriverWait wait;
    String expectedSummary;
    String expectedPDFSummary;
    String expectedCSVSummary;
    String expectedTxtSummary;

    public Level1AbstractSummary(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        wait = new WebDriverWait(driver, Duration.ofSeconds(100));
    }

    @FindBy(xpath = "//span[normalize-space(text())='Investigation and Research']")
    public WebElement investigateAndResearch;

    public boolean verifyInvestigateAndResearchVisible() {
        String expectedText = "Investigation and Research";

        wait.until(ExpectedConditions.visibilityOf(investigateAndResearch));

        if (investigateAndResearch.isDisplayed()) {
            String actualText = investigateAndResearch.getText();
            Assert.assertEquals(actualText, expectedText, "Expected Text: " + expectedText + " | Actual Text: " + actualText);

            Log.info("Expected Text: " + expectedText);
            Log.info("Actual Text: " + actualText);

        } else {
            Log.error("Investigation and Research element is NOT visible on the page!");
            Assert.fail("Investigation and Research element is NOT visible on the page!");
        }
        Log.info("Click to Investigation and Research");
        return investigateAndResearch.isDisplayed();
    }

    public void clickInvestigateAndResearchBtn() {
        if (verifyInvestigateAndResearchVisible()) {
            WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(investigateAndResearch));
            btn.click();
            Log.info("Clicked on 'Investigation and Research' button.");
        } else {
            Log.error("'Investigation and Research' button is not visible on the page.");
            throw new RuntimeException("❌ 'Investigation and Research' button is not visible on the page.");
        }
    }

    @FindBy(xpath = "//a[@href='/investigation-and-research/level-1']")
    public WebElement level1Link;

    public void clickLevel1() {
        wait.until(ExpectedConditions.elementToBeClickable(level1Link));
        level1Link.click();
        Log.info("Clicked on Level 1 link");
    }

    public boolean isElementVisible(WebElement element, String elementName) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
            wait.until(ExpectedConditions.visibilityOf(element));
            Log.info(elementName + "is visible.");
            return element.isDisplayed();
        } catch (Exception e) {
            Log.error("❌ " + elementName + " is NOT visible. or does not exist in DOM.");
            return false;
        }
    }

    public void clickOcsIncElement(String incidentId) {
        By ocsLocator = By.xpath("//span[contains(text(),'" + incidentId + "')]");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        try {
            WebElement ocsElement = wait.until(ExpectedConditions.visibilityOfElementLocated(ocsLocator));
            wait.until(ExpectedConditions.elementToBeClickable(ocsElement)).click();

            Log.info("Clicked on OCS Incident: " + incidentId);

        } catch (TimeoutException e) {
            Log.error("OCS Incident '" + incidentId + "' is not visible on the page!");
            throw new RuntimeException("❌ OCS Incident '" + incidentId + "' is not visible on the page!");
        }
    }

    @FindBy(xpath = "//span[contains(text(),'Investigate')]")
    public WebElement investigateBtn;

    @FindBy(xpath = "//p[normalize-space()='Are you sure you want to investigate?']")
    public WebElement confirmationMessage;

    public void clickInvestigateAndVerifyMessage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOf(investigateBtn));

        String actualButtonText = investigateBtn.getText();
        String expectedButtonText = "Investigate";
        Assert.assertEquals(actualButtonText, expectedButtonText,
                "❌ Investigate button text mismatch! Expected: '" + expectedButtonText + "' | Actual: '" + actualButtonText + "'");

        Log.info("Expected Button Text: " + expectedButtonText);
        Log.info("Actual Button Text: " + actualButtonText);
        // Click the button
        investigateBtn.click();
        Log.info("Clicked on Investigate button");

        // Wait for confirmation message
        wait.until(ExpectedConditions.visibilityOf(confirmationMessage));

        // Get confirmation message and assert
        String actualMessage = confirmationMessage.getText();
        String expectedMessage = "Are you sure you want to investigate?";
        Assert.assertEquals(actualMessage, expectedMessage,
                "❌ Confirmation message mismatch! Expected: '" + expectedMessage + "' | Actual: '" + actualMessage + "'");

        Log.info("Expected Confirmation Message: " + expectedMessage);
        Log.info("Actual Confirmation Message: " + actualMessage);
    }

    @FindBy(xpath = "//div[@data-portal='true']//button[2]")
    public WebElement yesButton;

    public void confirmInvestigationButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOf(yesButton));
        if (yesButton.isDisplayed()) {
            // Click action
            wait.until(ExpectedConditions.elementToBeClickable(yesButton)).click();
            Log.info("Click on Yes Button - Investigation started");
        } else {
            throw new RuntimeException("Element is not visible or not enabled.");
        }
    }

    @FindBy(xpath = "(//span[@class='m_811560b9 mantine-Button-label'][normalize-space()='No'])[1]")
    public WebElement noButton;

    public void clickNoButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOf(noButton));
        if (noButton.isDisplayed() && noButton.isEnabled()) {
            // Click action
            wait.until(ExpectedConditions.elementToBeClickable(noButton)).click();
            Log.info("Investigation is not started yet first start the investigation");
        } else {
            throw new RuntimeException("Element is not visible or not enabled.");
        }
    }

    @FindBy(css = ".lucide.lucide-plus.lucide-icon")
    public WebElement AddDocument;

    public void clickDocuments() {
        By documentsLocator = By.xpath("//button[.//span[text()='Documents']]");
        By overlayLocator = By.cssSelector(".mantine-Modal-overlay");  // overlay blocking the click

        int attempts = 0;

        while (attempts < 3) {
            try {
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

                // Wait for overlay to disappear
                wait.until(ExpectedConditions.invisibilityOfElementLocated(overlayLocator));

                // Wait until the element is visible and clickable
                WebElement documentsBtn = wait.until(ExpectedConditions.elementToBeClickable(documentsLocator));

                // Verify visibility
                Assert.assertTrue(documentsBtn.isDisplayed(), "❌ Documents element is not visible!");

                // Verify the text
                String actualText = documentsBtn.getText().trim();
                String expectedText = "Documents";
                Assert.assertEquals(actualText, expectedText,
                        "❌ Documents button text mismatch! Expected: '" + expectedText + "' | Actual: '" + actualText + "'");

                Log.info("Expected Documents Text: " + expectedText);
                Log.info("Actual Documents Text: " + actualText);

                // Click the button
                documentsBtn.click();
                Log.info("Clicked on Documents button");
                return; // exit method on success

            } catch (StaleElementReferenceException e) {
                attempts++;
                Log.info("Retrying click due to stale element... Attempt: " + attempts);
            } catch (TimeoutException e) {
                throw new RuntimeException("❌ Documents button not found or clickable!", e);
            }
        }
        throw new RuntimeException("❌ Failed to click Documents button after retries!");
    }


    public void clickAddDocument() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

        // Wait for overlay to disappear
        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                By.cssSelector(".mantine-Modal-overlay")
        ));

        // Now wait and click Add Document
        WebElement addDocBtn = wait.until(ExpectedConditions.elementToBeClickable(AddDocument));
        addDocBtn.click();
    }

    @FindBy(xpath = "//input[@placeholder='Name']")
    public WebElement nameInput;

    public void enterName(String name) {

        nameInput.sendKeys(name);
        Log.info("Enter the File Name : Test Document");
    }

    // Category dropdown (placeholder = "Select Category")
    @FindBy(xpath = "//input[@placeholder='Select Category']")
    public WebElement categoryDropdown;

    public void selectCategory(String categoryName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        try {
            // Locate the input by placeholder
            WebElement categoryInput = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//input[@placeholder='Select Category']")));

            // Click to open dropdown
            js.executeScript("arguments[0].click();", categoryInput);

            // Wait for and click the option
            WebElement option = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//div[contains(@class,'mantine-Select-option')]//span[normalize-space(text())='" + categoryName + "']")));

            js.executeScript("arguments[0].scrollIntoView(true);", option);
            js.executeScript("arguments[0].click();", option);

            // Verify input value updated
            WebElement selectedInput = driver.findElement(By.xpath("//input[@placeholder='Select Category']"));
            String selectedValue = selectedInput.getAttribute("value");
            if (!selectedValue.equals(categoryName)) {
                throw new RuntimeException("Category selection failed, expected: " + categoryName + " but got: " + selectedValue);
            }

        } catch (Exception e) {
            throw new RuntimeException("Failed to select category: " + categoryName, e);
        }
    }

    // Type dropdown (placeholder = "Select Type")
    @FindBy(xpath = "//input[@placeholder='Select Type']")
    public WebElement typeDropdown;

    public void selectType(String typeName) {
        typeDropdown.click(); // open dropdown
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));
        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='m_92253aa5 mantine-Select-option m_390b5f4']//span[contains(text(),'" + typeName + "')]")));
        option.click();

        // Verify selected value
        wait.until(ExpectedConditions.attributeToBe(typeDropdown, "value", typeName));
    }


    // Tags input (placeholder = "Enter tags (10 max)")
    @FindBy(xpath = "//input[@placeholder='Enter tags (10 max)']")
    public WebElement tagsInput;

    public void enterTags(String tag) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));
        tagsInput.sendKeys(tag);
        tagsInput.sendKeys(Keys.ENTER); // press enter to add
    }


    // File Description (textarea with placeholder)
    @FindBy(xpath = "//textarea[@placeholder='File Description']")
    public WebElement fileDescriptionInput;

    public void enterFileDescription(String desc) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));
        fileDescriptionInput.sendKeys(desc);
    }


    @FindBy(css = "button[data-size='xs']")
    public WebElement saveButton;

    public void verifySaveButtonIsDisabled() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));

        // Wait for the button to be present
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[.//span[text()='Save']]")));

        // Check if button is disabled
        boolean isDisabled = !saveButton.isEnabled() ||
                "true".equals(saveButton.getAttribute("data-disabled")) ||
                saveButton.getAttribute("disabled") != null;

        if (isDisabled) {
            Log.info("✅ Save button is disabled as expected before adding document.");
        } else {
            Log.info("❌ Save button is enabled. It should be disabled before adding document!");
            throw new RuntimeException("Save button verification failed!");
        }
    }

    @FindBy(css = "span[class='m_811560b9 mantine-Button-label'] img[alt='delhpi-icon']")
    public WebElement delhpiIcon;

    @FindBy(css = "div.richtext-flex.richtext-justify-end.richtext-gap-3.richtext-text-sm span")
    public WebElement targetElement;

    public void ClickOnDelhpiIcon() {
        delhpiIcon.click();
    }

    public void clickDelphiIcon() {
        delhpiIcon.click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        // Wait until the element is visible
        wait.until(ExpectedConditions.visibilityOf(targetElement));

        // Scroll into view
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", targetElement);
    }


    public By hiddenFileInput = By.xpath("//input[@type='file']");

    public void uploadAndVerify(String filePath, String expectedFileName) {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(hiddenFileInput));
            WebElement fileInputElement = driver.findElement(hiddenFileInput);

            fileInputElement.sendKeys(filePath);

            String fullPath = fileInputElement.getAttribute("value");
            String actualFileName = fullPath.substring(fullPath.lastIndexOf("\\") + 1);

            Assert.assertEquals(actualFileName, expectedFileName,
                    "❌ Uploaded file name mismatch! Expected: '" + expectedFileName + "' | Actual: '" + actualFileName + "'");

            Log.info("✅ Uploaded file name matches: " + actualFileName);

        } catch (Exception e) {
            throw new RuntimeException("❌ File upload failed for: " + expectedFileName + ". Error: " + e.getMessage());
        }
    }

    public void uploadDocxFile() {
        String filePath = "C:\\Users\\91876\\eclipse-workspace\\OCSAutomationTask\\src\\test\\java\\FileUploadFolder\\OCS User Stories.docx";
        String expectedFileName = "OCS User Stories.docx";
        uploadAndVerify(filePath, expectedFileName);
        Log.info("Summary generated for this file");
    }

    public void uploadPdfFile() {
        String filePath = "C:\\Users\\91876\\eclipse-workspace\\OCSAutomationTask\\src\\test\\java\\FileUploadFolder\\OCS User Stories.pdf";
        String expectedFileName = "OCS User Stories.pdf";
        uploadAndVerify(filePath, expectedFileName);
        Log.info("Summary generated for this file");
    }

    public void uploadCSVFile() {
        String filePath = "C:\\Users\\91876\\eclipse-workspace\\OCSAutomationTask\\src\\test\\java\\FileUploadFolder\\Incidents by aging.csv";
        String expectedFileName = "Incidents by aging.csv";
        uploadAndVerify(filePath, expectedFileName);
        Log.info("CSV file uploaded. No summary generated.");
    }

    public void uploadtxtFile() {
        String filePath = "C:\\Users\\91876\\eclipse-workspace\\OCSAutomationTask\\src\\test\\java\\FileUploadFolder\\Textfile.txt";
        String expectedFileName = "Textfile.txt";
        uploadAndVerify(filePath, expectedFileName);
        Log.info("TXT file uploaded.");
    }

    public void uploadPPTFile() {
        String filePath = "C:\\Users\\91876\\eclipse-workspace\\OCSAutomationTask\\src\\test\\java\\FileUploadFolder\\Samta Power Point template(Revised) - Copy.pptx";
        String expectedFileName = "Samta Power Point template(Revised) - Copy.pptx";
        uploadAndVerify(filePath, expectedFileName);
        Log.info("PPT file uploaded. No summary generated.");
    }

    public void uploadLargePdfFile() {
        String filePath = "C:\\Users\\91876\\eclipse-workspace\\OCSAutomationTask\\src\\test\\java\\FileUploadFolder\\sample_6mb.txt";
        String expectedFileName = "sample_6mb.txt";
        uploadAndVerify(filePath, expectedFileName);
        Log.info("⚠️  Large file uploaded. No summary generated.");
    }

    public void handleLargePdfFile() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        String expectedErrorMessage = "Upload failed. The file exceeds the size limit. Please upload a file smaller than 5MB";

        // 1️⃣ Verify the upload size error text
        WebElement errorTextElement = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//p[contains(text(),'Upload failed. The file exceeds the size limit')]")
        ));
        String actualErrorMessage = errorTextElement.getText().trim();

        Assert.assertEquals(actualErrorMessage, expectedErrorMessage, "❌ Upload size error message mismatch!");
        Log.info("✅ Upload Size Error Text Verified: " + actualErrorMessage);
        cancelAddDocument();
    }

    public void verifyUnsupportedFileUpload(String filePath, String expectedFileName, String expectedErrorMessage) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        // Upload the file (this should be your existing upload step)
        WebElement uploadInput = driver.findElement(By.cssSelector("input[type='file']"));
        uploadInput.sendKeys(filePath);

        // Wait for error message
        WebElement errorElement = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//p[contains(text(),'Unsupported file type. Please upload')]")
        ));

        // Get actual error message
        String actualErrorMessage = errorElement.getText().trim();

        // Assertion
        Assert.assertEquals(actualErrorMessage, expectedErrorMessage, "❌ Error message mismatch!");

        Log.info("✅ File uploaded: " + expectedFileName);
        Log.info("✅ Expected Error Message: " + expectedErrorMessage);
        Log.info("✅ Actual Error Message: " + actualErrorMessage);

    }

    public void cancelAddDocument() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));

        try {
            Thread.sleep(3000); // Ideally, replace this with proper wait
            driver.findElement(By.cssSelector("button[data-variant=\"outline\"][data-size=\"sm\"]:nth-of-type(2) svg.lucide-x"))
                    .click();
            Log.info("Clicked on cancel icon successfully.");

            // Wait until the confirm button is clickable
            Thread.sleep(2000);
            WebElement yesButton = driver.findElement(By.xpath("//button[.//span[normalize-space(text())='Yes']]"));
            yesButton.click();

//            WebElement buttonElement = driver.findElement(By.xpath("(//button[@type='button'])[43]"));
//            buttonElement.click();
            Log.info("Clicked on confirm button successfully.");

        } catch (Exception e1) {
            Log.error("Confirm button is not clickable.", e1);
        }
    }

    public void emoji() {
        String filePath = "C:\\Users\\91876\\eclipse-workspace\\OCSAutomationTask\\src\\test\\java\\FileUploadFolder\\emoji.docx";
        String expectedFileName = "emoji.docx";
        uploadAndVerify(filePath, expectedFileName);
        Log.info("No summary generated for this file");
    }


    public void uploadLogSecuredFile() {
        String expectedNotification = "Encrypted/Password-protected files are not supported.";
        String filePath = "C:\\Users\\91876\\eclipse-workspace\\OCSAutomationTask\\src\\test\\java\\FileUploadFolder\\upload_log_secured.pdf";
        String expectedFileName = "upload_log_secured.pdf";
        uploadAndVerify(filePath, expectedFileName);
        Log.info("No Summary generated for this file");
        ClickOnDelhpiIcon();
        handleNotification(expectedNotification);
//        handleNotification();
    }
   
    public void handleNotification(String expectedNotification) {
        try {
           
            // Wait for notification to appear
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    		  Thread.sleep(2000);
    		  WebElement notif = driver.findElement(By.xpath("(//div[@class='m_3feedf16 mantine-Notification-title'])[1]"));

            // Get notification text
    		Log.info("Expected Notification : " + expectedNotification);
            String actualNotification = notif.getText();
            Log.info("Actual Notification : " + actualNotification);

            Assert.assertEquals(actualNotification, expectedNotification, "Notification text mismatch");
            Log.info("Notification verified Successfully.");
            // Assert notification
//            if (actualNotification.equals(expectedNotification)) {
//                Log.info("Assertion Passed ✅");
//            } else {
            
//                System.out.println("Assertion Failed ❌");
//                System.out.println("Expected: " + expectedNotification);
//                System.out.println("Actual  : " + actualNotification);
//            }

            // Close notification
            WebElement closeBtn = driver.findElement(By.cssSelector("button.mantine-CloseButton-root"));
            closeBtn.click();
            Log.info("Notification closed");

        } catch (Exception e) {
            System.out.println("Notification not found or error: " + e.getMessage());
        }
    }

    public void uploadExcelFile() {
        String filePath = "C:\\Users\\91876\\eclipse-workspace\\OCSAutomationTask\\src\\test\\java\\FileUploadFolder\\SummaryBUG.xlsx";
        String expectedFileName = "SummaryBUG.xlsx";
        uploadAndVerify(filePath, expectedFileName);
        Log.info("⚠️  Excel file uploaded. No summary generated.");
    }


    public void uploadPNGFile() {
    	String expectedNotification = "File type .png is not allowed. Please upload a supported document format.";
        String filePath = "C:\\Users\\91876\\eclipse-workspace\\OCSAutomationTask\\src\\test\\java\\FileUploadFolder\\Incidents by aging.png";
        String expectedFileName = "Incidents by aging.png";
        uploadAndVerify(filePath, expectedFileName);
        Log.info("PNG file uploaded. No summary generated.");
        ClickOnDelhpiIcon();
        handleNotification(expectedNotification);
    }


    public void uploadjpgFile() {
    	String expectedNotification = "File type .jpg is not allowed. Please upload a supported document format.";
        String filePath = "C:\\Users\\91876\\eclipse-workspace\\OCSAutomationTask\\src\\test\\java\\FileUploadFolder\\shared image.jpg";
        String expectedFileName = "shared image.jpg";
        uploadAndVerify(filePath, expectedFileName);
        Log.info("⚠️  JPG file uploaded. No summary generated.");   
        ClickOnDelhpiIcon();
        handleNotification(expectedNotification);
    }
    
    public void uploadMP4File() {
        String expectedNotification = "File type .mp4 is not allowed. Please upload a supported document format.";
        String filePath = "C:\\Users\\91876\\eclipse-workspace\\OCSAutomationTask\\src\\test\\java\\FileUploadFolder\\sample-5s.mp4";
        String expectedFileName = "sample-5s.mp4";
        uploadAndVerify(filePath, expectedFileName);
        Log.info("No Summary generated for this file");
        ClickOnDelhpiIcon();
        handleNotification(expectedNotification);
//        handleNotification();
    }

    public void clickSaveButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));

        // 1. Wait until save button is visible
        wait.until(ExpectedConditions.visibilityOf(saveButton));
        Assert.assertTrue(saveButton.isDisplayed(), "❌ Save button is not visible on the page.");

        // 2. Wait until overlays/notifications are gone (important!)
        try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(
                    By.xpath("//div[contains(@class,'mantine-Notification-root')]")
            ));
        } catch (TimeoutException e) {
            // Ignore if no notification appears
        }

        // 3. Scroll into view
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", saveButton);

        // 4. Wait until it's clickable
        wait.until(ExpectedConditions.elementToBeClickable(saveButton));

        // 5. Try normal click, if intercepted → do JS click
        try {
            saveButton.click();
            Log.info("Save button is visible, Clicked on save button");
        } catch (ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", saveButton);
        }
    }

    public void clickShowFile() {
        By showFiles = By.cssSelector(".lucide.lucide-folder");
        int attempts = 0;
        while (attempts < 3) {
            try {
                WebElement folderIcon = driver.findElement(showFiles);
                folderIcon.click();
                return;
            } catch (StaleElementReferenceException e) {
                attempts++;
                Log.info("Retrying due to stale element... attempt " + attempts);
            }
        }
        throw new RuntimeException("Failed to click folder icon after retries");
    }

    @FindBy(css = "button:nth-child(3) span:nth-child(1) span:nth-child(2)")
    public WebElement viewIcon;

    public void clickViewIcon() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));

        // Wait until the View icon is visible
        wait.until(ExpectedConditions.visibilityOf(viewIcon));

        // Verify element is displayed
        Assert.assertTrue(viewIcon.isDisplayed(), "❌ View Icon is not visible on the page.");

        // Get actual text and compare with expected
        String actualText = viewIcon.getText().trim();
        String expectedText = "View";

        Assert.assertEquals(actualText, expectedText,
                "❌ View Icon text mismatch! Expected: '" + expectedText + "' | Actual: '" + actualText + "'");

        Log.info("Expected View Icon Text: " + expectedText);
        Log.info("Actual View Icon Text: " + actualText);

        // Click the View icon
        viewIcon.click();
        Log.info("Clicked on View icon.");
    }

    @FindBy(css = "button[class='mantine-focus-auto mantine-active m_220c80f2 m_606cb269 mantine-Modal-close m_86a44da5 mantine-CloseButton-root m_87cf2631 mantine-UnstyledButton-root'] svg")
    public WebElement cancelIcon;

    public void clickCancelIcon() {
        cancelIcon.click();
        wait = new WebDriverWait(driver, Duration.ofSeconds(100));
    }

    @FindBy(css = "body > div:nth-child(1) > div:nth-child(4) > main:nth-child(3) > div:nth-child(1) > div:nth-child(2) > div:nth-child(1) > div:nth-child(1) > div:nth-child(2) > div:nth-child(1) > div:nth-child(1) > div:nth-child(1) > div:nth-child(1) > div:nth-child(2) > table:nth-child(2) > tbody:nth-child(2) > tr:nth-child(2) > td:nth-child(1) > div:nth-child(1) > div:nth-child(2) > button:nth-child(2) > span:nth-child(1)")
    public WebElement downloadSummary;

    public void clickDownloadSummary() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        wait.until(ExpectedConditions.visibilityOf(downloadSummary));

        Assert.assertTrue(downloadSummary.isDisplayed(), "❌ Download button is not visible on the page.");

        String actualText = downloadSummary.getText().trim();
        String expectedText = "Download";

        Assert.assertEquals(actualText, expectedText,
                "❌ Download button text mismatch! Expected: '" + expectedText + "' | Actual: '" + actualText + "'");

        Log.info("Expected Download Button Text: " + expectedText);
        Log.info("Actual Download Button Text: " + actualText);

        downloadSummary.click();
        Log.info("Clicked on Download button.");
    }

    @FindBy(xpath = "//span[contains(text(),'View Summary')]")
    public WebElement viewSummary;

    public void clickViewSummary() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));

        // Wait until element is visible and clickable
        wait.until(ExpectedConditions.elementToBeClickable(viewSummary));

        // Verify element is displayed
        Assert.assertTrue(viewSummary.isDisplayed(), "❌ View Summary button is not visible on the page.");

        // Verify text of the element
        String actualText = viewSummary.getText().trim();
        String expectedText = "View Summary";

        Assert.assertEquals(actualText, expectedText,
                "❌ View Summary text mismatch! Expected: '" + expectedText + "' | Actual: '" + actualText + "'");

        Log.info("Expected Button : " + expectedText);
        Log.info("Actual Button : " + actualText);

        // Click the element
        viewSummary.click();
        Log.info("Clicked on View Summary button.");
    }

    public void getExpectedDocsSummary() {

        WebElement summaryElement = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//div[contains(normalize-space(text()), 'The document')]")
                )
        );
        // Get full text of the div
        String fullText = summaryElement.getText().trim();

        // Remove button text if present (like "Abstract") from the text
        String actualText = fullText.replace("Abstract", "").trim();
        expectedSummary = actualText;
        Log.info("Expected Summary: " + actualText);

    }

    public void getExpectedPDFSummary() {
        WebElement summaryElement = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
//                        By.xpath("//div[starts-with(normalize-space(text()), 'The documents')]")
                        By.xpath("//div[contains(normalize-space(text()), 'The document')]")
                )
        );

        String fullText = summaryElement.getText().trim();
        String actualText = fullText.replace("Abstract", "").trim();
        expectedPDFSummary = actualText;

        Log.info("Expected PDF Summary: " + actualText);
    }

    public void getExpectedCSVSummary() {
        WebElement summaryElement = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
//                        By.xpath("//div[starts-with(normalize-space(text()), 'The documents')]")
                        By.xpath("//div[contains(normalize-space(text()), 'The document')]")
                )
        );
        // Get full text of the div
        String fullText = summaryElement.getText().trim();

        // Remove button text if present (like "Abstract") from the text
        String actualText = fullText.replace("Abstract", "").trim();

        // ✅ Assign to the correct variable
        expectedCSVSummary = actualText;

        Log.info("Expected CSV Summary: " + actualText);
    }
    
    
    WebElement summaryElement = null; // Declare here so it's visible later
    public String getExpectedTxtSummary() {
        
        try {
            // 1️⃣ Try first XPath
            try {
                summaryElement = wait.until(
                        ExpectedConditions.presenceOfElementLocated(
                                By.xpath("//div[contains(normalize-space(text()), 'The document')]")
                        )
                );
            } catch (TimeoutException e) {
                // 2️⃣ If first XPath fails, try second XPath
                summaryElement = wait.until(
                        ExpectedConditions.presenceOfElementLocated(
                                By.xpath("//div[contains(normalize-space(text()), 'This document')]")
                        )
                );
            }

            // 3️⃣ Scroll into view to make it visible (if off-screen)
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", summaryElement);

            // 4️⃣ Wait until the element has some non-empty text
            wait.until(driver -> !summaryElement.getText().trim().isEmpty());

            // 5️⃣ Get the text
            String fullText = summaryElement.getText().trim();

            // 6️⃣ Remove unwanted labels (like Abstract)
            String actualText = fullText.replace("Abstract", "").trim();

            expectedTxtSummary = actualText;
            Log.info("✅ Expected Txt Summary: " + actualText);

            return actualText;

        } catch (TimeoutException e) {
            Log.error("❌ Timeout: Could not find summary element with text 'The document' or 'This document'", e);
            throw e;
        } catch (Exception e) {
            Log.error("❌ Unexpected error while fetching summary", e);
            throw e;
        }
    }



//    public String getExpectedTxtSummary() {
//        try {
//            // 1️⃣ Wait until the element is present in DOM (not necessarily visible)
//            WebElement summaryElement = wait.until(
//                    ExpectedConditions.presenceOfElementLocated(
////                        By.xpath("//div[contains(., 'The document')]")
//                            By.xpath("//div[contains(normalize-space(text()), 'The document') or contains(normalize-space(text()), 'This document')]]")
//                    )
//            );
//
//            // 2️⃣ Scroll into view to make it visible (if off-screen)
//            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", summaryElement);
//
//            // 3️⃣ Wait until the element has some non-empty text
//            wait.until(driver -> !summaryElement.getText().trim().isEmpty());
//
//            // 4️⃣ Get the text
//            String fullText = summaryElement.getText().trim();
//
//            // 5️⃣ Remove unwanted labels (like Abstract)
//            String actualText = fullText.replace("Abstract", "").trim();
//
//            expectedTxtSummary = actualText;
//            Log.info("✅ Expected Txt Summary: " + actualText);
//
//            return actualText;
//
//        } catch (TimeoutException e) {
//            Log.error("❌ Timeout: Could not find summary element with text 'The document'", e);
//            throw e;
//        } catch (Exception e) {
//            Log.error("❌ Unexpected error while fetching summary", e);
//            throw e;
//        }
//    }

//    public WebElement getExpectedTxtSummary() {
//    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//    	WebElement summaryElement = null;
//
//    	try {
//    	    // 🔹 First try: Look for "The document"
//    	    summaryElement = wait.until(
//    	        ExpectedConditions.presenceOfElementLocated(
//    	            By.xpath("//div[contains(normalize-space(text()), 'The document')]")
//    	        )
//    	    );
//    	    Log.info("Found element containing text: 'The document'");
//
//    	} catch (TimeoutException e1) {
//    	    try {
//    	        // 🔹 Fallback: Look for "This document"
//    	        summaryElement = wait.until(
//    	            ExpectedConditions.presenceOfElementLocated(
//    	                By.xpath("//div[contains(normalize-space(text()), 'This document')]")
//    	            )
//    	        );
//    	        Log.info("Found element containing text: 'This document'");
//    	    } catch (TimeoutException e2) {
//    	        Log.error("❌ Neither 'The document' nor 'This document' text found within timeout.");
//    	    }
//    	}
//
//    	if (summaryElement != null) {
//    	    Log.info("✅ Summary element text: " + summaryElement.getText());
//    	} else {
//    	    Log.warn("⚠️ No summary element found.");
//    	}
//    	return summaryElement;
//    }
    
   

    @FindBy(xpath = "//span[contains(text(),'Abstract')]")
    public WebElement addSummaryAbstract;

    public void clickAbstractButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));

        // Wait until element is clickable
        wait.until(ExpectedConditions.elementToBeClickable(addSummaryAbstract));

        // Verify element is displayed
        Assert.assertTrue(addSummaryAbstract.isDisplayed(), "❌ Summarize button is not visible on the page.");

        // Verify the text of the button
        String actualText = addSummaryAbstract.getText().trim();
        String expectedText = "Abstract";

        Assert.assertEquals(actualText, expectedText,
                "❌ Summarize button text mismatch! Expected: '" + expectedText + "' | Actual: '" + actualText + "'");

        Log.info("Expected Abstract Button Text: " + expectedText);
        Log.info("Actual Abstract Button Text: " + actualText);

        // Click the button
        addSummaryAbstract.click();
        Log.info("Clicked on Abstract button.");
    }

    @FindBy(xpath = "//span[normalize-space()='Details']")
    public WebElement detailsButton;

    public void clickDetailsButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));

        try {
            // Wait until element is visible and clickable
            wait.until(ExpectedConditions.elementToBeClickable(detailsButton));

            // Verify element is displayed
            Assert.assertTrue(detailsButton.isDisplayed(), "❌ Details button is not visible on the page.");

            // Verify the text of the button
            String actualText = detailsButton.getText().trim();
            String expectedText = "Details";

            Assert.assertEquals(actualText, expectedText,
                    "❌ Details button text mismatch! Expected: '" + expectedText + "' | Actual: '" + actualText + "'");

            Log.info("Expected Details Button Text: " + expectedText);
            Log.info("Actual Details Button Text: " + actualText);

            // Click the button
            detailsButton.click();
            Log.info("Clicked on Details button.");

        } catch (ElementClickInterceptedException e) {
            Log.error("Details button was not clickable: " + e.getMessage());
        } catch (TimeoutException e) {
            Log.error("Details button not found within timeout: " + e.getMessage());
        } catch (Exception e) {
            Log.error("Unexpected error while clicking Details button: " + e.getMessage());
        }
    }

    private By focalPartySummary = By.xpath("//h5[normalize-space()='Focal Party Summary']");
    private By relatedTransactions = By.xpath("//h5[normalize-space()='Related Transactions']");
    private By counterparties = By.xpath("//h5[normalize-space()='Counterparties']");

    public void scrollToSection(By locator, int offset) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        int retries = 3;
        for (int i = 0; i < retries; i++) {
            try {
                WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));

                if (!element.isDisplayed()) {
                    throw new RuntimeException("❌ Section not visible: " + locator);
                }

                js.executeScript("arguments[0].scrollIntoView(true);", element);
                js.executeScript("window.scrollBy(0, arguments[0]);", offset);

//                System.out.println("✅ Scrolled to section: " + element.getText());
                return; // success → exit loop
            } catch (StaleElementReferenceException e) {
                Log.info("⚠️ StaleElementReferenceException on " + locator + ", retrying... attempt " + (i + 1));
            }
        }
        throw new RuntimeException("❌ Failed to scroll to section after retries: " + locator);
    }


    public void scrollThroughFocalPartySections() throws InterruptedException {
        scrollToSection(focalPartySummary, 400);
        Thread.sleep(1000);

        scrollToSection(relatedTransactions, 400);
        Thread.sleep(1000);

        scrollToSection(counterparties, 400);
        Thread.sleep(2000);
    }

    @FindBy(xpath = "//h5[normalize-space()='Abstract']")
    public WebElement abstractHeader;

    public void verifyAbstractHeader() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));

        // Wait until element is visible
        wait.until(ExpectedConditions.visibilityOf(abstractHeader));

        // Verify the header is displayed
        Assert.assertTrue(abstractHeader.isDisplayed(), "❌ Abstract header is not visible on the page.");

        // Verify the text of the header
        String actualText = abstractHeader.getText().trim();
        String expectedText = "Abstract";

        Assert.assertEquals(actualText, expectedText,
                "❌ Abstract header text mismatch! Expected: '" + expectedText + "' | Actual: '" + actualText + "'");

        Log.info("Expected Abstract Header Text: " + expectedText);
        Log.info("Actual Abstract Header Text: " + actualText);
    }

    public void scrollFromAbstract() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(100));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // Locate the element
        WebElement element = wait.until(ExpectedConditions
                .visibilityOfElementLocated(By.xpath("//h5[normalize-space()='Abstract']")));

        // Scroll to the element
        js.executeScript("arguments[0].scrollIntoView(true);", element);

        // Add 500px offset below the element
        js.executeScript("window.scrollBy(0, 10);");

    }

    public String getActualDocsSummary() {
        // Wait until the <p> element is visible
        WebElement descriptionElement = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//div[@class='tiptap ProseMirror']//p")
                )
        );

        // Get text inside <p>
        String descriptionText = descriptionElement.getText();

        // Remove the prefix "Paragraph Text: Description:" if present and trim
        String trimmedText = descriptionText.replaceFirst("^Description:\\s*", "").trim();

        // Print the cleaned text
        Log.info("Actual Abstract Summary : " + trimmedText);
        return trimmedText;
    }

    public void verifyDynamicDocsSummary() {
        String actualSummary = getActualDocsSummary();
        String expecteddSummary = expectedSummary;

        // Compare using TestNG assertion
        Assert.assertEquals(actualSummary, expecteddSummary, "❌ Summary mismatch!");

        Log.info("✅ Summary verified successfully: Actual matches Expected.");
    }

    public String getActualPDFSummary() {
        // Wait for the PDF <h5> header
        WebElement pdfHeader = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[@class='tiptap ProseMirror']//h5[contains(text(),'.pdf')]")
        ));

        // From that header, get its following <p>
        WebElement descriptionElement = pdfHeader.findElement(By.xpath("following-sibling::p[1]"));

        // Extract text
        String descriptionText = descriptionElement.getText();

        // Clean prefix "Description:"
        String trimmedText = descriptionText.replaceFirst("^Description:\\s*", "").trim();

        Log.info("Actual Abstract PDF Summary : " + trimmedText);
        return trimmedText;
    }

    public void verifyDynamicPDFSummary() {
        String actualPDFSummary = getActualPDFSummary();
        String expecteddPDFSummary = expectedPDFSummary;

        // Compare using TestNG assertion
        Assert.assertEquals(actualPDFSummary, expecteddPDFSummary, "❌ Summary mismatch!");

        Log.info("✅ Summary verified successfully: Actual matches Expected.");
    }

    @FindBy(xpath = "//span[contains(text(),'Delete')]")
    public WebElement deleteSummary;

    public String getActualCSVSummary() {
        // Wait for the PDF <h5> header
        WebElement pdfHeader = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[@class='tiptap ProseMirror']//h5[contains(text(),'.csv')]")
        ));

        // From that header, get its following <p>
        WebElement descriptionElement = pdfHeader.findElement(By.xpath("following-sibling::p[1]"));

        // Extract text
        String descriptionText = descriptionElement.getText();

        // Clean prefix "Description:"
        String trimmedText = descriptionText.replaceFirst("^Description:\\s*", "").trim();

        Log.info("Actual Abstract CSV Summary : " + trimmedText);
        return trimmedText;
    }

    public void verifyDynamicCSVSummary() {
        String actualCSVSummary = getActualCSVSummary();
        String expecteddCSVSummary = expectedCSVSummary;

        // Compare using TestNG assertion
        Assert.assertEquals(actualCSVSummary, expecteddCSVSummary, "❌ Summary mismatch!");

        Log.info("Summary verified successfully: Actual matches Expected.");
    }

    public String getActualTxtSummary() {
        // Wait for the TXT <h5> header
        WebElement txtHeader = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//div[@class='tiptap ProseMirror']//h5[contains(text(),'.txt')]")
        ));

        // From that header, get its following <p>
        WebElement descriptionElement = txtHeader.findElement(By.xpath("following-sibling::p[1]"));

        // Extract text
        String descriptionText = descriptionElement.getText();

        // Clean prefix "Description:"
        String trimmedText = descriptionText.replaceFirst("^Description:\\s*", "").trim();

        Log.info("Actual Abstract TXT Summary : " + trimmedText);
        return trimmedText;
    }


    public void verifyDynamicTxtSummary() {
        String actualTxtSummary = getActualTxtSummary();
        String expecteddTxtSummary = expectedTxtSummary;

        // Compare using TestNG assertion
        Assert.assertEquals(actualTxtSummary, expecteddTxtSummary, "❌ Summary mismatch!");

        Log.info("✅ Summary verified successfully: Actual matches Expected.");
    }


    public void scrollFromAbstractToTxt() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(100));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // Locate the element
        WebElement element = wait.until(ExpectedConditions
                .visibilityOfElementLocated(By.xpath("//h5[normalize-space()='Abstract']")));

        // Scroll to the element
        js.executeScript("arguments[0].scrollIntoView(true);", element);

        // Add 500px offset below the element
        js.executeScript("window.scrollBy(0, 30);");
    }



    public void clickDeleteSummary() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        // Wait until Delete button is visible and clickable
        WebElement deleteBtn = wait.until(ExpectedConditions.elementToBeClickable(deleteSummary));

        // Assert visibility
        Assert.assertTrue(deleteBtn.isDisplayed(), "❌ Delete button is not visible!");

        // Assert text
        String expectedText = "Delete";
        String actualText = deleteBtn.getText().trim();
        Assert.assertEquals(actualText, expectedText,
                "❌ Delete button text mismatch! Expected: '" + expectedText + "' | Actual: '" + actualText + "'");

        // Log and click
        Log.info("Expected Delete Text: " + expectedText);
        Log.info("Actual Delete Text: " + actualText);
        deleteBtn.click();
        Log.info("✅ Clicked on Delete button");
    }


}
