package pages;

import java.time.Duration; 

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import utils.Screenshot;

public class SearchTrainPage {

	private WebDriver driver;
	private WebDriverWait wait;

	public SearchTrainPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	}

	public void enterFromLocation(String from) {

		wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#origin > span > input"))).click();
		driver.findElement(By.cssSelector("#origin > span > input")).sendKeys(from);
		wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#pr_id_1_list > li:nth-child(2)"))).click();
	}

	public void enterToLocation(String To)  {

		wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#destination > span > input"))).click();
		driver.findElement(By.cssSelector("#destination > span > input")).sendKeys(To);
		wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#pr_id_2_list > li:nth-child(1) > span"))).click();

	}

	public void selectTravelDate(String Date)  {

		wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#jDate > span > input"))).click();
		driver.findElement(By.xpath("//*[@id=\"jDate\"]/span/div/div/div[1]/a[2]/span")).click();
        driver.findElement(By.xpath("//*[@id=\"jDate\"]/span/div/div/div[1]/div")).click();
        driver.findElement(By.xpath("//*[@id=\"jDate\"]/span/div/div/div[2]/table/tbody/tr[3]/td[4]/a")).click();
	}
	
	public void clickSearchButton() throws InterruptedException{
			driver.findElement(By.xpath("//*[@id=\"divMain\"]/div/app-main-page/div/div/div[1]/div[1]/div[1]/app-jp-input/div/form/div[5]/div[1]/button"));
			
      }
    public void clickSearch()  {
		driver.findElement(By.xpath(
				"//*[@id=\"divMain\"]/div/app-main-page/div/div/div[1]/div[1]/div[1]/app-jp-input/div/form/div[5]/div[1]/button"))
				.click();// Clicks to find the trains 
	}
	 public void searchpage() {
	   	  String expresult=driver.findElement(By.cssSelector("#divMain > div > app-train-list > div.col-sm-9.col-xs-12 > div > div:nth-child(1")).getText();
	   	  String actresult="2 Results for NARASAPUR SECUNDERABAD JN | Wed, 16 Oct 2024 For Quota | General";
	   	  Assert.assertEquals(expresult, actresult);
	     }
	 public void clickonInvalidSearch() {
			   WebElement login = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(
						"//*[@id=\"divMain\"]/div/app-main-page/div/div/div[1]/div[1]/div[1]/app-jp-input/div/form/div[5]/div[1]/button")));
				login.click();
			 
				driver.findElement(By.cssSelector("#divMain > div > app-main-page > div > div > div.level_2.slanted-div > div.col-xs-12.remove-padding.tbis-box.tbis-box-pad > div:nth-child(1) > app-jp-input > p-confirmdialog > div")).getText();
		   }
}
