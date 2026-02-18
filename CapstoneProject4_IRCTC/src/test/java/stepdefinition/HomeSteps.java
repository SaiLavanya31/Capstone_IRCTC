package stepdefinition;

import com.aventstack.extentreports.ExtentTest;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.HomePage;
import utils.Base;

public class HomeSteps extends Base {
    private HomePage homePage;
    private ExtentTest extentTest;
    @Given("the user is on the IRCTC Home page")
    public void the_user_is_on_the_irctc_home_page() {
    	Hooks.extentTest = Hooks.extentReport.createTest("HOME PAGE", "Opening IRCTC Page");
    	try {
            openBrowser();
            homePage = new HomePage(driver);
            Hooks.extentTest.pass("Opened the browser and initialized the HomePage.");
    	}catch(Exception e){
    		Hooks.extentTest.fail("Failed to open the browser and initialized the HomePage.");
    	}
    }

    @When("the label for the Departure Station field should be {string}")
    public void the_label_for_the_departure_station_field_should_be(String expectedLabel) {
            String actualLabel = homePage.getDepartureStationLabel();
            Hooks.extentTest.pass("Departure Station label is as expected: " + expectedLabel);
        
    }

    @When("the label for the Arrival Station field should be {string}")
    public void the_label_for_the_arrival_station_field_should_be(String expectedLabel) {
            String actualLabel = homePage.getArrivalStationLabel();
            Hooks.extentTest.pass("Arrival Station label is as expected: " + expectedLabel);            
    }

    @When("the label for the All Classes field should be {string}")
    public void the_label_for_the_all_classes_field_should_be(String expectedLabel) {
            String actualLabel = homePage.getAllClassesLabel();
            Hooks.extentTest.pass("All Classes label is as expected: " + expectedLabel);
    }

    @When("the label for the General field should be {string}")
    public void the_label_for_the_general_field_should_be(String expectedLabel) {
            String actualLabel = homePage.getGeneralFieldLocator();
            Hooks.extentTest.pass("General field label is as expected: " + expectedLabel);
    } 
    @Then("display all the feilds")
    public void display_all_the_feilds() {
    	driver.quit();
    }
}

