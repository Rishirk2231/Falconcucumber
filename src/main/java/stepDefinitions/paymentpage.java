package stepDefinitions;

import java.util.List;
import java.util.Map;

import base.baseClass;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

import pages.PaymentPage;

public class paymentpage extends baseClass {

    PaymentPage pp =
            new PaymentPage(driver);

    @Given("User in payment page")
    public void user_in_payment_page()
            throws InterruptedException {

    	PaymentPage pp = new PaymentPage(driver);
        pp.verifyPaymentPage();
    }

    @Then("User enter payment details")
    public void user_enter_payment_details(
            io.cucumber.datatable.DataTable dataTable)
            throws InterruptedException {

        List<Map<String, String>> data =
                dataTable.asMaps(
                        String.class,
                        String.class
                );

        String owner =
                data.get(0).get("owner");

        String cardnumber =
                data.get(0).get("cardnumber");

        String month =
                data.get(0).get("Month");

        String year =
                data.get(0).get("Year");

        String cvv =
                data.get(0).get("CVV");

        pp.enterPaymentDetails(
                owner,
                cardnumber,
                month,
                year,
                cvv
        );
    }

    @Then("User clicks paynow button")
    public void User_clicks_paynow_button() {

        pp.clickPayNow();
    }
}