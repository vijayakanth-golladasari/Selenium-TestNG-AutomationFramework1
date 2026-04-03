package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.devtools.v120.page.Page;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class GmailPage extends Page {


	  @FindBy(how = How.XPATH, using = "//a[@aria-label='Gmail ']")
	  @CacheLookup
	  public WebElement gmailLink;
	  
	  @FindBy(how = How.LINK_TEXT, using = "Sign in")
	  @CacheLookup
	  public WebElement signInLink;
	  
	  @FindBy(how = How.XPATH, using = "//summary[@aria-label='Create an account']")
	  @CacheLookup
	  public WebElement createAnAccount;
	  
	  @FindBy(how = How.LINK_TEXT, using = "For my personal use")
	  @CacheLookup
	  public WebElement createAccountForPersonalUse;
	  
	  @FindBy(how = How.ID, using = "firstName")
	  @CacheLookup
	  public WebElement firstName;
	  
	  @FindBy(how = How.ID, using = "lastName")
	  @CacheLookup
	  public WebElement lastName;
	  
	  @FindBy(how = How.XPATH, using = "//span[text()='Next']")
	  @CacheLookup
	  public WebElement nextButton;
	  
	  @FindBy(how = How.XPATH, using = "//div[@id='birthdaygenderNext']")
	  @CacheLookup
	  public WebElement birthdaygenderNext;
	
	  @FindBy(how = How.XPATH, using = "//*[@aria-label='Month']")
	  @CacheLookup
	  public WebElement monthList;
	  
	  @FindBy(how = How.XPATH, using = "//div[@class='nTjNoe'][1]")
	  @CacheLookup
	  public WebElement monthDropDownMenu;
	  //
	  ///
	  @FindBy(how = How.XPATH, using = "//ul[@aria-label='Month']//li[1]")
	  @CacheLookup
	  public WebElement januaryMonth;
	  
	  @FindBy(how = How.XPATH, using = "//input[@id='year']/following::div[8]")
	  @CacheLookup
	  public WebElement genderDropDownMenu;
	  
	  @FindBy(how = How.XPATH, using = "//ul[@aria-label='Gender']//li[1]")
	  @CacheLookup
	  public WebElement femaleGender;
	  
	  @FindBy(how = How.ID, using = "day")
	  @CacheLookup
	  public WebElement day;
	  
	  @FindBy(how = How.ID, using = "year")
	  @CacheLookup
	  public WebElement year;
	  
	  @FindBy(how = How.ID, using = "gender")
	  @CacheLookup
	  public WebElement gender;
	  
	  
	  public GmailPage(WebDriver webDriver) {
	    super();
	    
	  }
	  

}
