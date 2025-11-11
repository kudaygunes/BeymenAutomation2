package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ProductDetailPage extends BasePage {

    @FindBy(xpath = "//span[@class='o-productDetail__description']")
    private WebElement productName;

    @FindBy(id = "priceNew")
    private WebElement productPrice;

    @FindBy(xpath = "//span[normalize-space()='L']")
    private WebElement size;
    /*
    @FindBy(xpath = "//span[@class='m-price__new']")
    private WebElement productPrice;
    */
    @FindBy(id = "addBasket")
    private WebElement addToCartButton;

    @FindBy(xpath = "//a[@title='Sepetim']")
    private WebElement cartIcon;

    @FindBy(xpath = "//div[contains(@class,'cookie')]//button[contains(text(),'Kabul')]")
    private WebElement cookieAcceptButton;

    @FindBy(xpath = "//select[@id='quantitySelect0-key-0']")
    private WebElement sizeDropdown;

    @FindBy(xpath = "//select[@id='quantitySelect0-key-0']/option[2]")
    private WebElement firstAvailableSize;

    private String productNameText;
    private String productPriceText;

    public ProductDetailPage(WebDriver driver) {
        super(driver);
    }

    public void selectSize(){
        click(size);
    }
    public void acceptCookiesIfPresent() {
        try {
            if (cookieAcceptButton.isDisplayed()) {
                click(cookieAcceptButton);
                logger.info("Çerez bildirimi kabul edildi");
                sleep(1000);
            }
        } catch (Exception e) {
            logger.info("Çerez bildirimi bulunamadı veya zaten kabul edilmiş");
        }
    }

    public String getProductName() {
        logger.info("Ürün adı alınıyor...");
        productNameText = getText(productName);
        return productNameText;
    }

    public String getProductPrice() {
        logger.info("Ürün fiyatı alınıyor...");
        productPriceText = getText(productPrice);
        return productPriceText;
    }

    public void addToCart() {
        logger.info("Ürün sepete ekleniyor...");

        // Beden seç
        try {
            scrollToElement(sizeDropdown);
            click(sizeDropdown);
            sleep(500);
            click(firstAvailableSize);
            logger.info("Beden seçildi");
            sleep(1000);
        } catch (Exception e) {
            logger.warn("Beden seçimi atlandı: " + e.getMessage());
        }

        scrollToElement(addToCartButton);
        click(addToCartButton);
        logger.info("Sepete ekle butonuna tıklandı");
        sleep(3000);
    }

    public void goToCart() {
        logger.info("Sepete gidiliyor...");
        click(cartIcon);
        sleep(2000);
    }

    public String getSavedProductName() {
        return productNameText;
    }

    public String getSavedProductPrice() {
        return productPriceText;
    }
}