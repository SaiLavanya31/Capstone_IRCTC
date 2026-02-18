package stepdefinition;
import com.aventstack.extentreports.ExtentTest;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.DepartureFirstPage;
import utils.Base;

public class DepartureFirstSteps extends Base {
    private DepartureFirstPage departureFirstPage;
    private ExtentTest extentTest;
    
    @Given("the user is on the irctc home page for booking Ticket")
    public void the_user_is_on_the_irctc_home_page_for_booking_ticket() {
    	Hooks.extentTest = Hooks.extentReport.createTest("DEPARTURE FIRST", "Opening IRCTC Page");
    	try {
    	    openBrowser();
            departureFirstPage = new DepartureFirstPage(driver);
            Hooks.extentTest.pass("Opened the browser and initialized the DepartureFirstPage.");
    	}catch(Exception e) {
    		Hooks.extentTest.fail(" Failed to open the browser and initialized the DepartureFirstPage.");
    	}
    }

    @When("the user enter {string} as the Departure station")
    public void the_user_enter_as_the_departure_station(String from) {
            departureFirstPage.enterFromLocation(from);
            Hooks.extentTest.pass("Entered Departure Station: " + from);
        
    }

    @When("the user enter {string} as the Arrival station")
    public void the_user_enter_as_the_arrival_station(String to) {
            departureFirstPage.enterToLocation(to);
            Hooks.extentTest.pass("Entered Arrival Station: " + to);
    }

    @When("the user select {string} as the date")
    public void the_user_select_as_the_date(String Date) {
            departureFirstPage.selectTravelDate(Date);
            Hooks.extentTest.pass("Selected Travel Date: " + Date);
    }

    @When("the user click the search button")
    public void the_user_click_the_search_button() {
            departureFirstPage.clickSearchButton();
            Hooks.extentTest.pass("Clicked the Search button.");
    }

    @When("the user click on Sort By Duration")
    public void the_user_click_on_sort_by_duration() {
            departureFirstPage.clickSortByDuration();
            Hooks.extentTest.pass("Clicked on Sort By Duration.");
    }

    @Then("Display All the Elements in the Sort By Duration")
    public void display_all_the_elements_in_the_sort_by_duration() {
            departureFirstPage.clickSortByDuration(); // Ensure this is the correct method if it’s supposed to display elements
            Hooks.extentTest.pass("Displayed all elements in Sort By Duration.");
    }

    @When("user clicks on Departure Late First")
    public void user_clicks_on_departure_late_first() {
            departureFirstPage.ClickDepartureLateFirst();
            Hooks.extentTest.pass("Clicked on Departure Late First.");
        }
    @Then("the train list is dispalyed")
    public void the_train_list_is_dispalyed() {
    	 driver.quit();
    }

}
