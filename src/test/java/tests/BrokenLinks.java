package tests;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import base.BaseTest;

public class BrokenLinks extends BaseTest {

	private int norOfBrokenLinks=0;

	@Test
	public void brokenLinksTest() {

		driver.get("http://www.deadlinkcity.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		List<WebElement> links = driver.findElements(By.tagName("a"));
		System.out.println("Tital links: " + links.size());
		for (WebElement link : links) {
			String hrefAttribute = link.getAttribute("href");
			try {
				if (hrefAttribute == null || hrefAttribute.isEmpty()) {
					System.out.println("Not possible to check");
				} else {
					URL linkURL;
					linkURL = new URL(hrefAttribute);

					HttpURLConnection conn = (HttpURLConnection) linkURL.openConnection();
					conn.connect();
					if(conn.getResponseCode()>=400) {
						System.out.println(hrefAttribute+"===>Broken link ");
						norOfBrokenLinks++;
					}else {
						System.out.println(hrefAttribute+"===> NOt abroken link");
					}
				}
				} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}

}
