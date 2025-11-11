package pages;

import base.BasePage;
import io.cucumber.java.PendingException;
import io.cucumber.java.tr.Ve;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium .WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage extends BasePage {

    @FindBy(id = "o-searchSuggestion__input")
    private WebElement searchBox;

    @FindBy(xpath = "//a[@class='bwi-logo']")
    private WebElement logo;

    @FindBy(xpath = "//button[@class='o-header__search--close']")
    private WebElement searchCloseButton;

    @FindBy(id = "onetrust-reject-all-handler")
    private WebElement cookie;

    @FindBy(id = "genderManButton")
    private WebElement manButton;

    @FindBy(id = "o-searchSuggestion__input")
    private WebElement suggestionInput;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void navigateToHomePage(String url) {
        logger.info("Ana sayfaya gidiliyor: " + url);
        driver.get(url);
    }

    public boolean isHomePageDisplayed() {
        logger.info("Ana sayfa kontrol ediliyor...");
        return isDisplayed(logo);
    }

    public void closePopUps()
    {
        click(cookie);
        click(manButton);
    }

    public void enterSearchKeyword(String keyword) {
        logger.info("Arama kutusuna kelime giriliyor: " + keyword);
            click(searchBox);
            sendKeys(searchBox, keyword);
        sleep(1000);
    }

    public void clearSearchBox() {
        logger.info("Arama kutusu temizleniyor...");
            click(searchBox);
            searchBox.clear();
        sleep(1000);
    }

    public void pressEnter() {
        logger.info("Enter tuşuna basılıyor...");
            searchBox.sendKeys(Keys.ENTER);
        sleep(2000);
    }
}