package pages;

import java.time.Duration;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductPage {

    WebDriver driver;

    public static Logger log =
            LogManager.getLogger(ProductPage.class);

    public ProductPage(WebDriver driver) {

        this.driver = driver;
    }

    By productsMenu =
            By.xpath("(//a[text()='Products'])[2]");

    By viewDetails =
            By.xpath("(//*[text()='View Details'])[1]");

    By addCartButtons =
            By.xpath("//button[contains(text(),'Add to Cart')]");

    By cartIcon =
            By.xpath("//*[@class='cart']//img");

    By productNames =
            By.xpath("//*[@class='prd_name_cart']/a");

    By checkoutBtn =
            By.id("checkoutbbtn");

    By prices =
            By.xpath("//span[contains(@class,'price_tx')]");

    By paymentBtn =
            By.xpath("//button[contains(@onclick,'placeOrder')]");

    public void addProducts() {

        driver.findElement(productsMenu).click();

        driver.findElement(viewDetails).click();

        for(int i=0; i<4; i++) {

            List<WebElement> products =
                    driver.findElements(addCartButtons);

            JavascriptExecutor js =
                    (JavascriptExecutor) driver;

            js.executeScript(
                    "arguments[0].click();",
                    products.get(i)
            );
        }

        log.info("4 products added");
    }

    public void openCart() {

        driver.findElement(cartIcon).click();

        log.info("Redirected to cart");
    }

    public void printProducts() {

        List<WebElement> prodname =
                driver.findElements(productNames);

        for(WebElement name : prodname) {

            System.out.println(name.getText());
        }

        log.info("Products displayed");
    }

    public void checkoutProducts() {

        driver.findElement(checkoutBtn).click();

        List<WebElement> priceList =
                driver.findElements(prices);

        double total = 0;

        for(WebElement price : priceList) {

            String amount =
                    price.getAttribute("innerText");

            amount = amount.replace("£", "").trim();

            total += Double.parseDouble(amount);
        }

        System.out.println(
                "Total Amount = £" + total
        );

        log.info("Checkout completed");
    }

    public void clickPaymentButton()
            throws InterruptedException {

        WebDriverWait wait =
                new WebDriverWait(
                        driver,
                        Duration.ofSeconds(20)
                );

        WebElement payment =
                wait.until(
                        ExpectedConditions
                        .elementToBeClickable(paymentBtn)
                );

        JavascriptExecutor js =
                (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].click();",
                payment
        );

        Thread.sleep(5000);

        log.info("Payment page opened");

        System.out.println(
                "PAYMENT PAGE URL = "
                + driver.getCurrentUrl()
        );
    }
}