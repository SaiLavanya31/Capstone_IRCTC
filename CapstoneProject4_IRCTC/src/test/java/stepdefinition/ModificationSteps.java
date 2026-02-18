package stepdefinition;

import com.aventstack.extentreports.ExtentTest;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.ModificationPage;
import utils.Base;

public class ModificationSteps extends Base {

    private ModificationPage modificationPage;
    private ExtentTest extentTest;
    @Given("the user is on the IRCTC home page for booking ticket")
    public void the_user_is_on_the_irctc_home_page_for_booking_ticket() {
    	Hooks.extentTest = Hooks.extentReport.createTest("MODIFICATION", "Opening IRCTC Page");
    	try {
            openBrowser();
            modificationPage = new ModificationPage(driver);
            Hooks.extentTest.pass("Opened the browser and initialized the ModificationPage.");
    	}catch(Exception e){
    		Hooks.extentTest.fail("Failed to open the browser and initialized the ModificationPage.");
    	}
    }

    @When("the user enter {string} as the Departure Station")
    public void the_user_enter_as_the_departure_station(String from) {
            modificationPage.enterFromLocation(from);
            Hooks.extentTest.pass("Entered Departure Station: " + from);
    }

    @When("the user enter {string} as the Arrival Station")
    public void the_user_enter_as_the_arrival_station(String to) {
            modificationPage.enterToLocation(to);
            Hooks.extentTest.pass("Entered Arrival Station: " + to);
    }

    @When("the user select {string} as the Date")
    public void the_user_select_as_the_date(String Date) {
            modificationPage.selectTravelDate(Date);
    }

    @When("the user click the Search button")
    public void the_user_click_the_search_button() {
            modificationPage.clickSearchButton();
            Hooks.extentTest.pass("Clicked the Search button.");
    }

    @When("user click on All Classes")
    public void user_click_on_all_classes() {
            modificationPage.clickallClasses();
            Hooks.extentTest.pass("Clicked on All Classes.");
    }

    @When("user click on the Modify Search")
    public void user_click_on_the_modify_search() {
            modificationPage.clickModifySearch();
            Hooks.extentTest.pass("Clicked on Modify Search.");
        }
    @Then("display the modification results")
    public void display_the_modification_results() {
    	driver.quit();
    }

}

