package pages;

import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PaymentPage {

    WebDriver driver;

    public static Logger log =
            LogManager.getLogger(PaymentPage.class);

    public PaymentPage(WebDriver driver) {

        this.driver = driver;
    }

    By owner =
            By.name("cardOwner");

    By card =
            By.id("cardNumber");

    By month =
            By.id("expMonth");

    By year =
            By.id("expYear");

    By cvv =
            By.id("cvv");

    By submit =
            By.id("submit");

    public void verifyPaymentPage()
            throws InterruptedException {

        WebDriverWait wait =
                new WebDriverWait(
                        driver,
                        Duration.ofSeconds(20)
                );

        wait.until(
                ExpectedConditions
                .urlContains("pay")
        );

        //Thread.sleep(5000);

        log.info("Payment page verified");

        System.out.println(
                driver.getCurrentUrl()
        );
    }

    public void enterPaymentDetails(
            String ownerName,
            String cardNumber,
            String expMonth,
            String expYear,
            String cvvNumber)
            throws InterruptedException {

        WebDriverWait wait =
                new WebDriverWait(
                        driver,
                        Duration.ofSeconds(20)
                );

        WebElement ownerField =
                wait.until(
                        ExpectedConditions
                        .visibilityOfElementLocated(owner)
                );

        JavascriptExecutor js =
                (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].scrollIntoView(true);",
                ownerField
        );

        Thread.sleep(2000);

        js.executeScript(
                "arguments[0].click();",
                ownerField
        );

        js.executeScript(
                "arguments[0].value=arguments[1];",
                ownerField,
                ownerName
        );

        driver.findElement(card)
              .sendKeys(cardNumber);

        Select monthDrop =
                new Select(
                        driver.findElement(month)
                );

        monthDrop.selectByVisibleText(expMonth);

        Select yearDrop =
                new Select(
                        driver.findElement(year)
                );

        yearDrop.selectByVisibleText(expYear);

        driver.findElement(cvv)
              .sendKeys(cvvNumber);

        log.info("Payment details entered");
    }

    public void clickPayNow() {

        WebDriverWait wait =
                new WebDriverWait(
                        driver,
                        Duration.ofSeconds(30)
                );

        WebElement payBtn =
                wait.until(
                        ExpectedConditions
                        .elementToBeClickable(submit)
                );

        payBtn.click();

        log.info("Pay now button clicked");
    }
}