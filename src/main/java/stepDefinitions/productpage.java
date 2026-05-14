package stepDefinitions;

import base.baseClass;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import pages.ProductPage;

public class productpage extends baseClass {

    ProductPage pp =
            new ProductPage(driver);

    @Given("user added four products")
    public void user_added_four_products() {

        pp.addProducts();
    }

    @When("user redirects to cart page")
    public void user_redirects_to_cart_page() {

        pp.openCart();
    }

    @Then("user takes the product list in text")
    public void user_takes_the_product_list_in_text() {

        pp.printProducts();
    }

    @Then("user clicks checkout button")
    public void user_clicks_checkout_button() {

        pp.checkoutProducts();
    }

    @Then("user clicks make payment button")
    public void user_clicks_make_payment_button()
            throws InterruptedException {

        pp.clickPaymentButton();
    }
}