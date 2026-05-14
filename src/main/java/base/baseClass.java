package base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;
import utils.ConfigReader;

public class baseClass {

    public static WebDriver driver;

    public void browserSetup() {

        ConfigReader cr = new ConfigReader();

        String browser = cr.getBrowser();

        if(driver == null) {

            if(browser.equalsIgnoreCase("chrome")) {

                WebDriverManager.chromedriver().setup();

                driver = new ChromeDriver();
            }

            else if(browser.equalsIgnoreCase("edge")) {

                WebDriverManager.edgedriver().driverVersion("148.0.3967.54").setup();

                driver = new EdgeDriver();
            }

            else if(browser.equalsIgnoreCase("firefox")) {

                WebDriverManager.firefoxdriver().setup();

                driver = new FirefoxDriver();
            }

            else {

                System.out.println("Invalid Browser");
            }

            driver.get(cr.getUrl());

            driver.manage().window().maximize();

            driver.manage().timeouts()
                  .implicitlyWait(Duration.ofSeconds(10));
        }
    }
}