package base;

import java.io.IOException;
import java.net.URL;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.Capabilities;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;
import utilities.DriverFactory;
import utilities.SuiteConfiguration;

/**
 * Base class for TestNG-based test classes
 */
public class BaseTest {

	protected static URL gridHubUrl = null;
	protected static String baseUrl;
	protected static Capabilities capabilities;
	protected WebDriver driver;
	protected static SuiteConfiguration config;
	@BeforeSuite
	public void initTestSuite() throws IOException {
		config = new SuiteConfiguration();
		baseUrl = config.getProperty("site.url");
		if (config.hasProperty("grid.url") && !"".equals(config.getProperty("grid.url"))) {
			gridHubUrl = new URL(config.getProperty("grid.url"));
		}
		capabilities = config.getCapabilities();
	}

	@BeforeClass
	@Parameters({ "browser", "os" })
	public void initWebDriver(String browser, String os) throws IOException {
		driver = DriverFactory.initDriver(browser, os);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	}

	@AfterSuite(alwaysRun = true)
	public void tearDown() {
		driver.quit();
	}

}
