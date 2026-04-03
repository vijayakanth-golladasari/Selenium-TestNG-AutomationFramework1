package tests;

import org.openqa.selenium.support.PageFactory;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.GmailPage;
import pages.HomePage;
import utilities.SeleniumWrappers;
import java.time.Duration;
import utilities.MultiDataProvider;

@Listeners(listener.MyTestListener.class)
public class GmailTest extends BaseTest {

	private HomePage homePage;
	private GmailPage gmailPage;
	private SeleniumWrappers seleniumWrappers;

	@BeforeMethod
	public void initPageObjects() {
		homePage = PageFactory.initElements(driver, HomePage.class);
		gmailPage = PageFactory.initElements(driver, GmailPage.class);
		seleniumWrappers = new SeleniumWrappers(driver);
	}

	@Test(dependsOnMethods = { "createGmailAccount" })
	public void testGmailLink() {

		driver.get(baseUrl);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		Assert.assertEquals("Gmail", (gmailPage.gmailLink.getText()));
	}

	@Test(dataProvider = "excelData", dataProviderClass = MultiDataProvider.class)
	public void createGmailAccount(String firstName, String lastName) throws InterruptedException {

		driver.get(baseUrl);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		seleniumWrappers.click(homePage.gmail);
		seleniumWrappers.click(gmailPage.createAnAccount);
		seleniumWrappers.click(gmailPage.createAccountForPersonalUse);
		seleniumWrappers.sendKeys(gmailPage.firstName, firstName);
		seleniumWrappers.sendKeys(gmailPage.lastName, lastName);
		seleniumWrappers.click(gmailPage.nextButton);
		seleniumWrappers.sendKeys(gmailPage.day, "01");
		seleniumWrappers.sendKeys(gmailPage.year, "2000");
		seleniumWrappers.click(gmailPage.monthDropDownMenu);
		seleniumWrappers.click(gmailPage.januaryMonth);
		seleniumWrappers.click(gmailPage.genderDropDownMenu);
		seleniumWrappers.click(gmailPage.femaleGender);
		seleniumWrappers.click(gmailPage.birthdaygenderNext);
		Thread.sleep(5000);

	}
}