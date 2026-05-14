package pages;

import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

    WebDriver driver;

    public static Logger log =
            LogManager.getLogger(LoginPage.class);

    public LoginPage(WebDriver driver) {

        this.driver = driver;
    }

    By closePopup = By.id("closePopup");

    By loginIcon =
            By.xpath("//*[@class='usr_login']//img");

    By username = By.id("username");

    By password = By.id("password");

    By loginButton = By.id("login_button");

    public void openLoginPage() {

        driver.findElement(closePopup).click();

        driver.findElement(loginIcon).click();

        log.info("Login page opened");
    }

    public void enterUsername(String user) {

        WebDriverWait wait =
                new WebDriverWait(driver,
                        Duration.ofSeconds(10));

        WebElement emailField =
                wait.until(
                        ExpectedConditions
                        .elementToBeClickable(username)
                );

        emailField.clear();

        emailField.sendKeys(user);

        log.info("Username entered");
    }

    public void enterPassword(String pass) {

        driver.findElement(password).clear();

        driver.findElement(password)
              .sendKeys(pass);

        log.info("Password entered");
    }

    public void clickLogin() {

        driver.findElement(loginButton).click();

        log.info("Login button clicked");
    }
}