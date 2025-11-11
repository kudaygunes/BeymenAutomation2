package base;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;

    private final int TIMEOUT = 2; // Maksimum bekleme süresi (saniye)
    protected static final Logger logger = LogManager.getLogger(BasePage.class);

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(3));
        PageFactory.initElements(driver, this);
    }


    public void clickWithJS(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        // Element'in tıklanmasını zorlar.
        js.executeScript("arguments[0].click();", element);
    }
    protected void click(WebElement element) {
        //wait.until(ExpectedConditions.elementToBeClickable(element));
        element.click();
        logger.info("Element tıklandı: " + element);
    }

    protected void sendKeys(WebElement element, String text) {
        //wait.until(ExpectedConditions.visibilityOf(element));
        element.clear();
        element.sendKeys(text);
        logger.info("Text girildi: " + text);
    }

    protected void clearText(WebElement element) {
        //wait.until(ExpectedConditions.visibilityOf(element));
        element.clear();
        logger.info("Text temizlendi");
    }

    protected String getText(WebElement element) {
        //wait.until(ExpectedConditions.visibilityOf(element));
        String text = element.getText();
        logger.info("Text alındı: " + text);
        return text;
    }

    protected boolean isDisplayed(WebElement element) {
        try {
            //wait.until(ExpectedConditions.visibilityOf(element));
            boolean displayed = element.isDisplayed();
            logger.info("Element görünürlük durumu: " + displayed);
            return displayed;
        } catch (Exception e) {
            logger.warn("Element bulunamadı veya görünür değil");
            return false;
        }
    }

    protected void scrollToElement(WebElement element) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", element);
        logger.info("Elemente kaydırıldı");
        sleep(500);
    }

    protected void sleep(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            logger.error("Sleep hatası: " + e.getMessage());
        }
    }


}