package tests;
import base.BaseTest;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class GoogleTest extends BaseTest {

	@BeforeMethod
	public void launchBrowser() {
		driver.get(baseUrl);
	}
    @Test
    public void verifyTitle() {

        System.out.println(driver.getTitle());
    }
   
}