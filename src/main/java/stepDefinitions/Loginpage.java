package stepDefinitions;

import base.baseClass;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import pages.LoginPage;

public class Loginpage extends baseClass {

    LoginPage lp =
            new LoginPage(driver);

    @Given("user is on login page")
    public void user_is_on_login_page() {

        lp.openLoginPage();
    }

    @When("user enters username {string}")
    public void user_enters_username(String username) {

        lp.enterUsername(username);
    }

    @When("user enters password {string}")
    public void user_enters_password(String password) {

        lp.enterPassword(password);
    }

    @Then("user clicks submit button")
    public void user_clicks_submit_button() {

        lp.clickLogin();
    }

    @Then("user clicks submit button and status is {string}")
    public void user_clicks_submit_button_and_status_is(
            String status) {

        System.out.println(status);
    }
}