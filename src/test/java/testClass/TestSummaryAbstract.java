package testClass;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import base.Base;
import logUtility.Log;
import pageObjectModel.Level1AbstractSummary;
import pageObjectModel.LoginPage;

public class TestSummaryAbstract extends Base {

	LoginPage loginPage;
	Level1AbstractSummary summary;

	@BeforeClass
	public void loginAndInvestigate() throws Exception {

		loginPage = new LoginPage(driver);
		loginPage.testLoginWithExcelData();
		loginPage.verifyDelhpiChatbot();
		loginPage.closePopup();
		summary = new Level1AbstractSummary(driver);
		summary.verifyInvestigateAndResearchVisible();
		summary.clickInvestigateAndResearchBtn();
		summary.clickLevel1();
		summary.clickOcsIncElement("OCS_Inc_0008765");
	}

	@Test(priority = 0)
	public void Investigate() {

		summary.clickInvestigateAndVerifyMessage();
		summary.clickNoButton();
		Log.info("Clicked No button Investigation is not started yet first start the investigation and add Document");
		summary.clickDocuments();
		Log.info("Click on Add document button");
		summary.clickAddDocument();
		Log.info("Investigation Not Started");
		summary.clickInvestigateAndVerifyMessage();
		summary.confirmInvestigationButton();
	}

//	@Test(priority = 1)
//	public void documentUpload() throws InterruptedException {
//
//		summary.clickAddDocument();
//		summary.enterName("Test Document");
//		summary.selectCategory("AML");
//		summary.selectType("AML Compliance Call Report");
//		summary.enterTags("KYC");
//		summary.enterFileDescription("Testing");
//		summary.uploadDocxFile();
//		summary.clickDelphiIcon();
////        logger.info("Click on Delphi Icon summary generate button");
////        summary.clickCancelAndVerifySaveDisabled();
////        summary.uploadDocxFile();
//		Log.info("Click on Delphi Icon summary generate button");
//		summary.clickSaveButton();
//		Log.info("Save button is visible, Click on Save Button");
//		summary.clickShowFile();
//		summary.clickViewIcon();
//		summary.clickCancelIcon();
//		Log.info("Click on Cancel Icon");
//		summary.clickDownloadSummary();
//		summary.clickViewSummary();
//		summary.getExpectedDocsSummary();
////      summary.getExpectedFileNameFromTable();
//		summary.clickAbstractButton();
//		summary.clickDetailsButton();
//		summary.scrollThroughFocalPartySections();
//		summary.verifyAbstractHeader();
//
//		summary.scrollFromAbstract();
////      summary.verifyDocumentSummarySection();
//		summary.verifyDynamicDocsSummary();
//		summary.clickDocuments();
//		summary.clickShowFile();
//		summary.clickDeleteSummary();
//	}

//	@Test(priority = 2)
//	public void PDFUpload() throws InterruptedException {
//
//		summary.clickAddDocument();
//		summary.enterName("Test Document");
//		summary.selectCategory("AML");
//		summary.selectType("AML Compliance Call Report");
//		summary.enterTags("KYC");
//		summary.enterFileDescription("Testing");
//		summary.uploadPdfFile();
//		summary.clickDelphiIcon();
//		Log.info("Click on Delphi Icon summary generate button");
////        summary.clickCancelAndVerifySaveDisabled();
////        summary.uploadPdfFile();
////        summary.clickOnDelphiIcon();
////        logger.info("Click on Delphi Icon summary generate button");
//		summary.clickSaveButton();
//		Log.info("Save button is visible, Click on Save Button");
//		summary.clickShowFile();
//		summary.clickViewIcon();
//		summary.clickCancelIcon();
//		Log.info("Click on Cancel Icon");
//		summary.clickDownloadSummary();
//		summary.clickViewSummary();
//		summary.getExpectedPDFSummary();
////        summary.getExpectedFileNameFromTable();
//		summary.clickAbstractButton();
//		summary.clickDetailsButton();
//		summary.scrollThroughFocalPartySections();
//		summary.verifyAbstractHeader();
//		summary.scrollFromAbstract();
////        summary.verifyDocumentSummarySection();
//		summary.verifyDynamicPDFSummary();
//		summary.clickDocuments();
//		summary.clickShowFile();
//		summary.clickDeleteSummary();
//	}

//	@Test(priority = 3)
//	public void CSVUpload() throws InterruptedException {
//
//		summary.clickAddDocument();
//		summary.enterName("Test Document");
//		summary.selectCategory("AML");
//		summary.selectType("AML Compliance Call Report");
//		summary.enterTags("KYC");
//		summary.enterFileDescription("Testing");
//		summary.uploadCSVFile();
//		summary.clickDelphiIcon();
//		Log.info("Click on Delphi Icon summary generate button");
////        summary.clickCancelAndVerifySaveDisabled();
////        summary.uploadCSVFile();
////        summary.clickOnDelphiIcon();
////        logger.info("Click on Delphi Icon summary generate button");
//		summary.clickSaveButton();
//		Log.info("Save button is visible, Click on Save Button");
//		summary.clickShowFile();
//		summary.clickViewIcon();
//		summary.clickCancelIcon();
//		Log.info("Click on Cancel Icon");
//		summary.clickDownloadSummary();
//		summary.clickViewSummary();
//		summary.getExpectedCSVSummary();
////      summary.getExpectedFileNameFromTable();
//		summary.clickAbstractButton();
//		summary.clickDetailsButton();
//		summary.scrollThroughFocalPartySections();
//		summary.verifyAbstractHeader();
//		summary.scrollFromAbstractToTxt();
////      summary.scrollFromAbstractToComments();
////      summary.verifyDocumentSummarySection();
//		summary.verifyDynamicCSVSummary();
//		summary.clickDocuments();
//		summary.clickShowFile();
//		summary.clickDeleteSummary();
//	}

//	@Test(priority = 4)
//	public void TxtUpload() throws InterruptedException {
//
//		summary.clickAddDocument();
//		summary.enterName("Test Document");
//		summary.selectCategory("AML");
//		summary.selectType("AML Compliance Call Report");
//		summary.enterTags("KYC");
//		summary.enterFileDescription("Testing");
//		summary.uploadtxtFile();
//		summary.clickDelphiIcon();
//		Log.info("Click on Delphi Icon summary generate button");
////        summary.clickCancelAndVerifySaveDisabled();
////        summary.uploadtxtFile();
////        summary.clickOnDelphiIcon();
////        logger.info("Click on Delphi Icon summary generate button");
//		summary.clickSaveButton();
//		Log.info("Save button is visible, Click on Save Button");
//		summary.clickShowFile();
//		summary.clickViewIcon();
//		summary.clickCancelIcon();
//		Log.info("Click on Cancel Icon");
//		summary.clickDownloadSummary();
//		summary.clickViewSummary();
//		summary.getExpectedTxtSummary();
////      summary.getExpectedFileNameFromTable();
//		summary.clickAbstractButton();
//		summary.clickDetailsButton();
//		summary.scrollThroughFocalPartySections();
//		summary.verifyAbstractHeader();
//		summary.scrollFromAbstractToTxt();
////        summary.scrollFromAbstractToComments();
////        summary.verifyDocumentSummarySection();
//		summary.verifyDynamicTxtSummary();
//		summary.clickDocuments();
//		summary.clickShowFile();
//		summary.clickDeleteSummary();
//	}

//	@Test(priority = 5)
//	public void OnekbBinUpload() throws InterruptedException {
//		String filePath = "C:\\Users\\91876\\eclipse-workspace\\OCSAutomation\\src\\test\\java\\FileUploadFolder\\1kb.bin";
//		String expectedFileName = "1kb.bin";
//		String expectedErrorMessage = "Unsupported file type. Please upload a .pdf, .jpg, .png, .doc, .docx, .xls, or .xlsx file";
//		summary.clickAddDocument();
//		summary.enterName("Test Document");
//		summary.selectCategory("AML");
//		summary.selectType("AML Compliance Call Report");
//		summary.enterTags("KYC");
//		summary.enterFileDescription("Testing");
//		summary.verifyUnsupportedFileUpload(filePath, expectedFileName, expectedErrorMessage);
//		summary.cancelAddDocument();
//	}

//	@Test(priority = 6)
//	public void SixMBUpload() throws InterruptedException {
//		summary.clickAddDocument();
//		summary.enterName("Test Document");
//		summary.selectCategory("AML");
//		summary.selectType("AML Compliance Call Report");
//		summary.enterTags("KYC");
//		summary.enterFileDescription("Testing");
//		summary.uploadLargePdfFile();
//		summary.handleLargePdfFile();
//	}

//	@Test(priority = 7)
//	public void LogFileUpload() throws InterruptedException {
//		summary.clickAddDocument();
//		summary.enterName("Test Document");
//		summary.selectCategory("AML");
//		summary.selectType("AML Compliance Call Report");
//		summary.enterTags("KYC");
//		summary.enterFileDescription("Testing");
//		summary.uploadLogSecuredFile();
//		summary.clickSaveButton();
//	}

//	@Test(priority = 8)
//	public void uploadPNGFile() throws InterruptedException {
//
//		summary.clickAddDocument();
//		summary.enterName("Test Document");
//		summary.selectCategory("AML");
//		summary.selectType("AML Compliance Call Report");
//		summary.enterTags("KYC");
//		summary.enterFileDescription("Testing");
//		summary.uploadPNGFile();
//		Log.info("No summary generated for PNG file");
//		summary.clickSaveButton();
//		Log.info("PNG upload case verified");
//		summary.clickShowFile();
//		summary.clickViewIcon();
//		summary.clickCancelIcon();
//		Log.info("Click on Cancel Icon");
////		summary.clickDownloadSummary();
//		summary.clickDeleteSummary();
//	}

//	@Test(priority = 9)
//	public void JPEGUpload() throws InterruptedException {
//
//		summary.clickAddDocument();
//		summary.enterName("Test Document");
//		summary.selectCategory("AML");
//		summary.selectType("AML Compliance Call Report");
//		summary.enterTags("KYC");
//		summary.enterFileDescription("Testing");
//		summary.uploadjpgFile();
//		Log.info("No summary generated for JPEG File");
//		summary.clickSaveButton();
//		Log.info("Save button is visible, Click on Save Button");
//		summary.clickShowFile();
//		summary.clickViewIcon();
//		summary.clickCancelIcon();
//		Log.info("Click on Cancel Icon");
//		summary.clickDownloadSummary();
//		summary.clickDeleteSummary();
//	}

//	@Test(priority = 10)
//	public void uploadMP4File() throws InterruptedException {
//
//		summary.clickAddDocument();
//		summary.enterName("Test Document");
//		summary.selectCategory("AML");
//		summary.selectType("AML Compliance Call Report");
//		summary.enterTags("KYC");
//		summary.enterFileDescription("Testing");
//		summary.uploadMP4File();
//		Log.info("No summary generated for MP4 File");
//		summary.clickSaveButton();
//		Log.info("Save button is visible, Click on Save Button");
//		summary.clickShowFile();
//		summary.clickViewIcon();
//		summary.clickCancelIcon();
//		Log.info("Click on Cancel Icon");
//		summary.clickDownloadSummary();
//		summary.clickDeleteSummary();
//	}

//	@Test(priority = 11)
//	public void emoji() {
//
//		summary.clickAddDocument();
//		summary.enterName("Test Document");
//		summary.selectCategory("AML");
//		summary.selectType("AML Compliance Call Report");
//		summary.enterTags("KYC");
//		summary.enterFileDescription("Testing");
//		summary.emoji();
//		Log.info("No summary generated for Emoji File");
//		summary.ClickOnDelhpiIcon();
//		summary.clickSaveButton();
//		Log.info("Save button is visible, Click on Save Button");
//		summary.clickShowFile();
//		summary.clickViewIcon();
//		summary.clickCancelIcon();
//		Log.info("Click on Cancel Icon");
//		summary.clickDownloadSummary();
//		summary.clickDeleteSummary();
//	}

//	@Test(priority = 12)
//	public void PPTUpload() {
//
//		summary.clickAddDocument();
//		summary.enterName("Test Document");
//		summary.selectCategory("AML");
//		summary.selectType("AML Compliance Call Report");
//		summary.enterTags("KYC");
//		summary.enterFileDescription("Testing");
//		summary.uploadPPTFile();
//		Log.info("No summary generated for PPT file");
//		summary.ClickOnDelhpiIcon();
//		summary.clickSaveButton();
//		Log.info("Save button is visible, Click on Save Button");
//		summary.clickShowFile();
//		summary.clickViewIcon();
//		summary.clickCancelIcon();
//		Log.info("Click on Cancel Icon");
//		summary.clickDownloadSummary();
//		summary.clickDeleteSummary();
//	}

//	@Test(priority = 13)
//	public void ExcelUpload() throws InterruptedException {
//
//		summary.clickAddDocument();
//		summary.enterName("Test Document");
//		summary.selectCategory("AML");
//		summary.selectType("AML Compliance Call Report");
//		summary.enterTags("KYC");
//		summary.enterFileDescription("Testing");
//		summary.uploadExcelFile();
//		Log.info("No summary generated for Excel File");
//		summary.ClickOnDelhpiIcon();
//		summary.clickSaveButton();
//		Log.info("Save button is visible, Click on Save Button");
//		summary.clickShowFile();
//		summary.clickViewIcon();
//		summary.clickCancelIcon();
//		Log.info("Click on Cancel Icon");
//		summary.clickDownloadSummary();
//		summary.clickDeleteSummary();
//	}

	@Test(priority = 14)
	public void mutlipleFile() throws InterruptedException {
		summary.clickAddDocument();
		summary.enterName("Test Document");
		summary.selectCategory("AML");
		summary.selectType("AML Compliance Call Report");
		summary.enterTags("KYC");
		summary.enterFileDescription("Testing");
		summary.uploadDocxFile();
		summary.uploadPdfFile();
		summary.clickDelphiIcon();
		Log.info("Summary generated for Pdf File");
		summary.clickSaveButton();
		Log.info("Save button is visible, Click on Save Button");
		summary.clickShowFile();
		summary.clickViewSummary();
		summary.getExpectedPDFSummary();
//      summary.getExpectedFileNameFromTable();
		summary.clickAbstractButton();
		summary.clickDetailsButton();
		summary.scrollThroughFocalPartySections();
		summary.verifyAbstractHeader();
		summary.scrollFromAbstract();
//      summary.verifyDocumentSummarySection();
		summary.verifyDynamicPDFSummary();
		summary.clickDocuments();
		summary.clickShowFile();
		summary.clickDeleteSummary();

	}

}
