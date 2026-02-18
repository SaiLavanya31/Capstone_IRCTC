package pages;

import java.time.Duration; 

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ModificationPage {

	private WebDriverWait wait;
	private WebDriver driver;

	public ModificationPage(WebDriver driver) {

		this.driver = driver;
		this.wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	}

	public void enterFromLocation(String From)  {
		wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#origin > span > input"))).click();
		driver.findElement(By.cssSelector("#origin > span > input")).sendKeys(From);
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
        driver.findElement(By.xpath("//*[@id=\"jDate\"]/span/div/div/div[2]/table/tbody/tr[5]/td[5]/a")).click();
	}

	public void clickSearchButton() {

		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"divMain\"]/div/app-main-page/div/div/div[1]/div[1]/div[1]/app-jp-input/div/form/div[5]/div[1]/button"))).click();

	}

	public void clickallClasses()  {
        
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"divMain\"]/div/app-train-list/div[2]/app-modify-search/div/form/div[2]/div[1]/div[4]/p-dropdown/div/div[3]/span"))).click();

		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"divMain\"]/div/app-train-list/div[2]/app-modify-search/div/form/div[2]/div[1]/div[4]/p-dropdown/div/div[4]/div/ul/p-dropdownitem[6]/li"))).click();
	}

	public void clickModifySearch() {
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"divMain\"]/div/app-train-list/div[2]/app-modify-search/div/form/div[3]/button[1]"))).click();
		

	}

}

