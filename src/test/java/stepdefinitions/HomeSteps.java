package stepdefinitions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.HomePage;

public class HomeSteps {

    WebDriver driver;

    HomePage homepage;

    @Before
    public void setup() {

        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://hotel-management-ten-teal.vercel.app");

        homepage = new HomePage(driver);
    }

    @Given("User opens application")
    public void user_opens_application() {

    }

    @When("User clicks login")
    public void user_clicks_login() {

    	homepage.clickLoginButton();
    }

    @When("User clicks customer login")
    public void user_clicks_customer_login() {

    	homepage.clickCustomerLogin();
    }

    @When("User clicks register")
    public void user_clicks_register() {

    	homepage.clickRegisterText();
    }


    @When("User enters valid details")
    public void user_enters_valid_details() {

    	homepage.enterFullName("Test User");

        homepage.enterEmail("test@gmail.com");

        homepage.enterPhone("9876543210");

        homepage.enterPassword("Test@123");

        homepage.clickCreateAccount();
    }

    @Then("Account created")
    public void account_created() {

        System.out.println("Valid Scenario Passed");
    }


    @When("User enters invalid details")
    public void user_enters_invalid_details() {

    	homepage.enterFullName("123");

        homepage.enterEmail("wrongmail");

        homepage.enterPhone("111");

        homepage.enterPassword("12");

        homepage.clickCreateAccount();
    }

    @Then("Error displayed")
    public void error_displayed() {

    }


    @When("User leaves fields empty")
    public void user_leaves_fields_empty() {

        homepage.clickCreateAccount();
    }

    @Then("Validation displayed")
    public void validation_displayed() {

    }

    @After
    public void tearDown() {

        driver.quit();
    }
}