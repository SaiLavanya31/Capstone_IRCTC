//Name:-C.Sai lavanya
//Date:-02-09-2024
//Description:- Step definition for Reqres
package stepdefinition;

import static io.restassured.RestAssured.baseURI;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import static org.hamcrest.Matchers.lessThan;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;

public class ReqresSteps {
	ExtentReports extentReport = Hooks.extentReport;
	ExtentTest extentTest = Hooks.extentTest;
	Response res;
	
	@Given("I have a base URI of {string}")
	public void i_have_a_base_uri_of(String URL) {
		baseURI = URL;
		//extentTest.info("Base URI to setup" + baseURI);
	}

	@When("I send a GET request to {string}")
	public void i_send_a_get_request_to(String endPoint) {
		extentTest = extentReport.createTest("GET Request");
		extentTest.pass("GET request sent to"+ endPoint);
		res = given()
	    		.log().all()
	    	    .when()
	    	        .get(endPoint);
	}

	@Then("the response status code should be {int}")
	public void the_response_status_code_should_be(Integer stsCode) {
		res.then()
	       .log().all()
	       .statusCode(stsCode);
		extentTest.info("Expected status code"+stsCode+",Actual status code" +res.getStatusCode());
		extentTest.pass("Status code validation passed");
	}
	
	@When("I send a POST request to {string} with body as {string}")
	public void i_send_a_post_request_to_with_body_as(String endPoint, String reqBody) {
		extentTest = extentReport.createTest("POST Request");
		extentTest.pass("POST request to"+ endPoint+"with body as" +reqBody);
		res = given()
	    		.log().all()
	    		.body(reqBody)
	    	  .when()
	    		 .post(endPoint);
		
	}

	@Then("the response time less than {int}")
	public void the_response_time_less_than(Integer milSec) {
		extentTest.info("Excepted response time"+milSec+",Actual response time" +res.getTime());
		res.then()
		   .time(lessThan(milSec.longValue()));
		extentTest.pass("The response time validation passed");
	}

	@When("I send a PUT request to {string} with body as {string}")
	public void i_send_a_put_request_to_with_body_as(String endPoint, String reqBody) {
		extentTest = extentReport.createTest("PUT Request");
		extentTest.pass("PUT request to"+ endPoint+"with body as" +reqBody);

		res = given()
	    		.log().all()
	    		.body(reqBody)
	    		.when()
	    		    .put(endPoint);
	}
	@When("I send a PATCH request to {string} with body as {string}")
	public void i_send_a_patch_request_to_with_body_as(String endPoint, String reqBody) {
		extentTest = extentReport.createTest("PATCH Request");
		extentTest.pass("PATCH request to"+ endPoint+"with body as" +reqBody);

		res = given()
	    		.log().all()
	    		.body(reqBody)
	    		.when()
	    		    .put(endPoint);
	}
	@When("I send a DELETE request to {string}")
	public void i_send_a_delete_request_to(String endPoint) {
		extentTest = extentReport.createTest("DELETE Request");
		extentTest.pass("DELETE request sent to"+ endPoint);
		res = given()
	    		.log().all()
	    	    .when()
	    	        .get(endPoint);
	}

}
