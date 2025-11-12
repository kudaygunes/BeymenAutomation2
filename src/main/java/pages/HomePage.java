package pages;

import base.BasePage;
import io.cucumber.java.PendingException;
import io.cucumber.java.tr.Ve;
import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage extends BasePage {

    @FindBy(xpath = "//input[@placeholder='Ürün, Marka Arayın']")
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

    public void closePopUps() {
        click(cookie);
        click(manButton);
    }

    public void clickSearchBox() {
        clickWithJS(searchBox);
    }


    public void enterSearchKeyword(String keyword) {
        logger.info("Arama kutusuna kelime giriliyor: " + keyword);
        clickWithJS(searchBox);
        sendKeys(searchBox, keyword);
        //sleep(1000);
    }

    public void enterSearchKeywordAgain(String keyword) {
        logger.info("Arama kutusuna kelime giriliyor: " + keyword);
        clickWithJS(suggestionInput);
        sendKeys(suggestionInput, keyword);
        //sleep(1000);
    }

    public void clickSearchBoxAgain() {
        clickWithJS(suggestionInput);
    }

    public void clearSearchBox() {
        logger.info("Arama kutusu temizleniyor...");
        // Önce elemente focus yap
        suggestionInput.click();
        //sleep(500);
        // Ctrl+A ile tümünü seç ve sil
        suggestionInput.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        suggestionInput.sendKeys(Keys.BACK_SPACE);
        logger.info("Arama kutusu başarıyla temizlendi");
        //sleep(500);
    }

    /*
    public void clearSearchBox() {
        logger.info("Arama kutusu temizleniyor...");
        // Backspace ile tüm karakterleri sil
        String currentValue = searchBox.getAttribute("value");
        for (int i = 0; i < currentValue.length(); i++) {
            searchBox.sendKeys(Keys.BACK_SPACE);
        }
        logger.info("Arama kutusu başarıyla temizlendi");
        sleep(500);
    }*/

    public void pressEnter() {
        logger.info("Enter tuşuna basılıyor...");
        suggestionInput.sendKeys(Keys.ENTER);
        //sleep(2000);
    }
}