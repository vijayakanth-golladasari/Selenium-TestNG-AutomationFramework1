package utilities;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class SeleniumWrappers {

	protected static WebDriver driver;
	protected WebDriverWait wait;
	protected Actions action;
	public SeleniumWrappers(WebDriver driver) {
		SeleniumWrappers.driver = driver;
	}
	public void click(WebElement element) {
		
		element.click();
	}
	public void sendKeys(WebElement element, String text) {
		element.sendKeys(text);
	}
	
	public void clear(WebElement element) {
		element.clear();
	}
	public String getText(WebElement element) {
		return element.getText();
	}
	public String getAttribute(WebElement element, String attribute) {
		return element.getAttribute(attribute);
	}
	public static WebElement waitForElement(By locator, int seconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(seconds));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }	

	public void selectDropDownByValue(WebElement element, String value) {
		Select select=new Select(element);
		select.selectByValue(value);
	}
	public void selectDropDownByIndex(WebElement element, int index) {
		Select select=new Select(element);
		select.selectByIndex(index);
	}
	public void selectDropDownByVisibleText(WebElement element, String text) {
		Select select=new Select(element);
		select.selectByVisibleText(text);
	}
	public void moveToElementClick(WebElement element) {
		action=new Actions(driver);
		action.moveToElement(element).click().build().perform();
	}
	
	public void clickByJavascript(WebElement element) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", element);

	}
}
