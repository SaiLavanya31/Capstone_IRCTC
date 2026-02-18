package stepdefinition;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.SearchTrainPage;
import utils.Base;
import utils.Screenshot;

public class SearchTrainSteps extends Base {
    private SearchTrainPage searchTrainPage;
    private ExtentTest extentTest;
    @Given("The user is on the irctc home page for Booking Ticket")
    public void the_user_is_on_the_irctc_home_page_for_booking_ticket() {
            Hooks.extentTest = Hooks.extentReport.createTest("Search Train", "Opening IRCTC Page");
        	try {
                openBrowser();
                searchTrainPage = new SearchTrainPage(driver);
                Hooks.extentTest.pass("Opened the browser and initialized the searchTrainPage.");
        	}catch(Exception e){
        		Hooks.extentTest.fail("Failed to open the browser and initialized the searchTrainPage.");
        	}
    }

    @When("The user enters {string} as the departure station")
    public void the_user_enters_as_the_departure_station(String from) {
            searchTrainPage.enterFromLocation(from);
            Hooks.extentTest.pass("Entered Departure Station: " + from);
    }

    @When("The user enters {string} as the arrival station")
    public void the_user_enters_as_the_arrival_station(String to) {
            searchTrainPage.enterToLocation(to);
            Hooks.extentTest.pass("Entered Arrival Station: " + to);
    }

    @When("The user selects {string} as the date")
    public void the_user_selects_as_the_date(String Date) {
            searchTrainPage.selectTravelDate(Date);
            Hooks.extentTest.pass("Selected Travel Date: " + Date);
    }
    @When("The user click on the search")
    public void the_user_click_on_the_search() {
       searchTrainPage.clickSearch();
       Hooks.extentTest.pass("Clicked the Search button.");
    }
    @Then("validate search page")
    public void validate_search_page() {
    	searchTrainPage.clickSearch();
        Hooks.extentTest.pass("User Validate Search Page.");
        driver.quit();
    }
    @When("The user clicks the search button")
    public void the_user_clicks_the_search_button() throws InterruptedException {
    		try {
    			searchTrainPage.clickonInvalidSearch();
    			Hooks.extentTest.pass("User click on the search button");
    			String screenshotPath = Screenshot.captureScreenshotBase64(driver, "Search_Button_Error");
    			Hooks.extentTest.fail("IRCTC on launching IRCTC",
    					MediaEntityBuilder.createScreenCaptureFromBase64String(screenshotPath).build());
    		} catch (Exception e) {
    			extentTest.fail("User failed to click search button: " + e.getMessage());
    		}
    }
}


