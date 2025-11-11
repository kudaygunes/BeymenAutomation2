package utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

public class Driver {
    private static final Logger logger = LogManager.getLogger(Driver.class);
    private static WebDriver driver;

    private Driver() {
        // Private constructor - Singleton pattern
    }

    public static WebDriver getDriver() {
        if (driver == null) {
            logger.info("WebDriver başlatılıyor...");
            WebDriverManager.chromedriver().setup();

            ChromeOptions options = new ChromeOptions();
            options.addArguments("--start-maximized");
            options.addArguments("--disable-notifications");
            options.addArguments("--disable-popup-blocking");

            driver = new ChromeDriver(options);
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));

            logger.info("WebDriver başarıyla başlatıldı");
        }
        return driver;
    }

    public static void quitDriver() {
        if (driver != null) {
            logger.info("WebDriver kapatılıyor...");
            driver.quit();
            driver = null;
            logger.info("WebDriver başarıyla kapatıldı");
        }
    }
}