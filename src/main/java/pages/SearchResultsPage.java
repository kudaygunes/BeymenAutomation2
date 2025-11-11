package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;
import java.util.Random;

public class SearchResultsPage extends BasePage {

    @FindBy(xpath = "(//div[@class='m-productImageList__item'])[2]")
    private List<WebElement> productList;

    @FindBy(xpath = "//div[@class='m-productCard__desc']")
    private List<WebElement> productDescriptions;

    public SearchResultsPage(WebDriver driver) {
        super(driver);
    }

    public void selectRandomProduct() {
        logger.info("Rastgele ürün seçiliyor...");

        if (productList.isEmpty()) {
            logger.error("Ürün listesi boş!");
            throw new RuntimeException("Hiç ürün bulunamadı");
        }

        logger.info("Toplam " + productList.size() + " ürün bulundu");

        // Rastgele bir index seç
        Random random = new Random();
        int randomIndex = random.nextInt(productList.size());

        logger.info("Seçilen ürün indexi: " + randomIndex);

        WebElement selectedProduct = productList.get(randomIndex);
        scrollToElement(selectedProduct);
        sleep(1000);
        click(selectedProduct);

        logger.info("Rastgele ürün seçildi ve tıklandı");
        sleep(2000);
    }
}