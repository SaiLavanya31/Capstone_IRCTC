package pages;

import org.openqa.selenium.By; 
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage {

	private WebDriver driver;
	
	private By departureStationFieldLocator = By.xpath("//*[@id=\"origin\"]/span/input"); 
	private By arrivalStationFieldLocator = By.xpath("//*[@id=\"destination\"]/span/input"); 
	private By allClassesFieldLocator = By.xpath("//*[@id=\"journeyClass\"]/div"); 
	private By generalFieldLocator = By.xpath("//*[@id=\"journeyQuota\"]/div"); 
	
	public HomePage(WebDriver driver) {

		this.driver = driver;
	}
	public String getFieldLabel(By locator) {
		WebElement field = driver.findElement(locator);
		return field.getText();
	}

	public String getDepartureStationLabel() {
		driver.findElement(departureStationFieldLocator).click();
		return null;
	}

	public String getArrivalStationLabel() {
		driver.findElement(arrivalStationFieldLocator).click();
		return null;
	}

	public String getAllClassesLabel() {
		driver.findElement(allClassesFieldLocator).click();
		return null;
	}

	public String getGeneralFieldLocator() {
		driver.findElement(generalFieldLocator).click();
		return null;
	}

}
