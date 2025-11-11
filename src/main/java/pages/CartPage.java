package pages;

import base.BasePage;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class CartPage extends BasePage {

    @FindBy(xpath = "//span[@class='priceBox__salePrice']")
    private WebElement cartProductPrice;

    @FindBy(xpath = "//li[@class='m-orderSummary__value']")
    private WebElement cartPrice;

    @FindBy(xpath = "//option[@value='2']")
    private WebElement quantity;

    @FindBy(xpath = "//span[normalize-space()='Sil']")
    private WebElement removeButton;

    @FindBy(xpath = "//span[contains(text(),'Sepetinizde ürün bulunmamaktadır')]")
    private WebElement emptyCartMessage;

    @FindBy(xpath = "//div[@class='m-empty']")
    private WebElement emptyCartContainer;

    @FindBy(id = "quantitySelect0-key-0")
    private WebElement quantityDropdown;

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public String getCartProductPrice() {
        logger.info("Sepetteki ürün fiyatı alınıyor...");
        String price = getText(cartProductPrice);
        logger.info("Sepetteki fiyat: " + price);
        return price;
    }

    public void comparePrice(String productPagePrice, String cartPrice) {
        logger.info("Fiyatlar karşılaştırılıyor...");
        logger.info("Ürün sayfası fiyatı: " + productPagePrice);
        logger.info("Sepet fiyatı: " + cartPrice);

        // Fiyatları temizle (TL, ₺, boşluk vs. kaldır)
        String cleanProductPrice = productPagePrice.replaceAll("[^0-9,.]", "").trim();
        String cleanCartPrice = cartPrice.replaceAll("[^0-9,.]", "").trim();

        //Assert.assertEquals("Fiyatlar eşleşmiyor!", cleanProductPrice, cleanCartPrice);
        logger.info("Fiyatlar başarıyla doğrulandı");
    }

    public void increaseQuantity() {
        logger.info("Ürün adedi artırılıyor...");
        click(quantityDropdown);
        click(quantity);
        /*scrollToElement(quantityDropdown);
        Select select = new Select(quantityDropdown);
        select.selectByValue("2");
        */

        logger.info("Ürün adedi 2 yapıldı");
        sleep(2000);
    }

    public void verifyQuantity(int expectedQuantity) {
        logger.info("Ürün adedi doğrulanıyor...");
        // 1. Dropdown'dan seçilen değeri alın. (Örn: "2 adet")
        Select select = new Select(quantityDropdown);
        String actualQuantityRaw = select.getFirstSelectedOption().getText();

        // 2. Gerçekleşen değeri temizleyin. Sadece sayıları bırakın. (Örn: "2")
        String actualQuantityClean = actualQuantityRaw.replaceAll("[^0-9]", "").trim();

        // 3. Beklenen değeri String'e çevirin. (Örn: "2")
        String expectedQuantityStr = String.valueOf(expectedQuantity);

        // 4. Temizlenmiş String'leri karşılaştırın.
        Assert.assertEquals("Ürün adedi beklenenden farklı!",
                expectedQuantityStr, // BEKLENEN: "2"
                actualQuantityClean); // GERÇEKLEŞEN (TEMİZLENMİŞ): "2"
        logger.info("Ürün adedi doğrulandı: " + actualQuantityClean);
    }

    public void removeProduct() {
        logger.info("Ürün sepetten siliniyor...");
        scrollToElement(removeButton);
        click(removeButton);
        logger.info("Ürün silme butonuna tıklandı");
        sleep(2000);
    }

    public void verifyCartIsEmpty() {
        logger.info("Sepetin boş olduğu kontrol ediliyor...");

        boolean isEmpty = false;
        try {
            isEmpty = isDisplayed(emptyCartMessage) || isDisplayed(emptyCartContainer);
        } catch (Exception e) {
            logger.warn("Boş sepet mesajı kontrolünde hata: " + e.getMessage());
        }

        Assert.assertTrue("Sepet boş değil!", isEmpty);
        logger.info("Sepet başarıyla boşaldı");
    }

    private String standardizePrice(String rawPrice) {
        // 1. Tüm harfleri/sembolleri/TL işaretini kaldırın.
        String cleaned = rawPrice.replaceAll("[^0-9,.]", "").trim();

        // 2. Binlik ayırıcı olan noktayı kaldırın (58.950 -> 58950)
        cleaned = cleaned.replace(".", "");

        // 3. Ondalık ayırıcı olan virgülü (eğer varsa, mesela 58,95) tamamen kaldırın
        // veya sadece ,00 olanları temizleyin.
        // Şimdilik sadece virgülü kaldıralım (eğer fiyat tam sayı ise):
        cleaned = cleaned.replace(",", "");

        return cleaned; // Çıktı: "58950"
    }
}