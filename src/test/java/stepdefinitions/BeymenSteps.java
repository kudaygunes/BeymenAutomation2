package stepdefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.PendingException;
import io.cucumber.java.tr.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import pages.*;
import utils.Driver;
import utils.ExcelReader;
import utils.FileWriter;

public class BeymenSteps {
    private static final Logger logger = LogManager.getLogger(BeymenSteps.class);

    private WebDriver driver;
    private HomePage homePage;
    private SearchResultsPage searchResultsPage;
    private ProductDetailPage productDetailPage;
    private CartPage cartPage;

    @Before
    public void setUp() {
        logger.info("=".repeat(70));
        logger.info("Test senaryosu başlıyor...");
        logger.info("=".repeat(70));
        driver = Driver.getDriver();
        homePage = new HomePage(driver);
        searchResultsPage = new SearchResultsPage(driver);
        productDetailPage = new ProductDetailPage(driver);
        cartPage = new CartPage(driver);
    }

    @After
    public void tearDown() {
        logger.info("=".repeat(70));
        logger.info("Test senaryosu tamamlandı");
        logger.info("=".repeat(70));
        Driver.quitDriver();
    }

    @Diyelimki("kullanıcı www.beymen.com sitesine gider")
    public void kullanici_sitesine_gider() {
        homePage.navigateToHomePage("https://www.beymen.com/");
    }

    @Ozaman("ana sayfanın açıldığı doğrulanır")
    public void ana_sayfanin_acildigi_dogrulanir() {
        homePage.isHomePageDisplayed();
        logger.info("Ana sayfa başarıyla açıldı");
    }

    @Ve("popuplar kapatılır")
    public void popuplarKapatılır() {
        homePage.closePopUps();
    }

    @Ve("arama kutucuğuna tıklanır")
    public void aramaKutucuğunaTıklanır() {
        homePage.clickSearchBox();
    }

    @Ve("arama kutucuğuna Excel'den {string} sutun {string} satırdaki kelime girilir")
    public void arama_kutucuguna_exceldan_kelime_girilir(String column, String row) {
        String keyword = ExcelReader.getCellValue(Integer.parseInt(column), Integer.parseInt(row));
        homePage.enterSearchKeyword(keyword);
    }

    @Ve("arama kutucuğundaki metin silinir")
    public void arama_kutucugundaki_metin_silinir() {
        homePage.clearSearchBox();
    }

    @Ve("arama kutucuğuna tekrar tıklanır")
    public void aramaKutucuğunaTekrarTıklanır() {
        homePage.clickSearchBoxAgain();
    }

    @Ve("klavyeden Enter tuşuna basılır")
    public void klavyeden_enter_tusuna_basilir() {
        homePage.pressEnter();
    }

    @Ve("sergilenen ürünlerden rastgele bir ürün seçilir")
    public void sergilenen_urunlerden_rastgele_bir_urun_secilir() {
        searchResultsPage.selectRandomProduct();
    }

    @Ve("seçilen ürünün bilgileri dosyaya yazılır")
    public void secilen_urunun_bilgileri_dosyaya_yazilir() {
        productDetailPage.acceptCookiesIfPresent();
        String productName = productDetailPage.getProductName();
        String productPrice = productDetailPage.getProductPrice();
        FileWriter.writeProductInfo(productName, productPrice);
    }

    @Ve("ürün sepete eklenir")
    public void urun_sepete_eklenir() {
        productDetailPage.addToCart();
        productDetailPage.goToCart();
    }

    @Ozaman("ürün sayfasındaki fiyat ile sepetteki fiyat karşılaştırılır")
    public void urun_sayfasindaki_fiyat_ile_sepetteki_fiyat_karsilastirilir() {
        String productPagePrice = productDetailPage.getSavedProductPrice();
        String cartPrice = cartPage.getCartProductPrice();
        cartPage.comparePrice(productPagePrice, cartPrice);
    }

    @Ve("ürün adedi {int} yapılır")
    public void urun_adedi_yapilir(Integer quantity) {
        cartPage.increaseQuantity();
    }

    @Ozaman("ürün adedinin {int} olduğu doğrulanır")
    public void urun_adedinin_oldugu_dogrulanir(Integer expectedQuantity) {
        cartPage.verifyQuantity(expectedQuantity);
    }

    @Ve("ürün sepetten silinir")
    public void urun_sepetten_silinir() {
        cartPage.removeProduct();
    }

    @Ozaman("sepetin boş olduğu doğrulanır")
    public void sepetin_bos_oldugu_dogrulanir() {
        cartPage.verifyCartIsEmpty();
    }

    @Ve("ürünün bedeni seçilir")
    public void ürününBedeniSeçilir() {
        productDetailPage.selectAnyAvailableSize();
    }

    @Ve("bu sefer arama kutucuğuna Excel'den {string} sutun {string} satırdaki kelime girilir")
    public void buSeferAramaKutucuğunaExcelDenSutunSatırdakiKelimeGirilir(String column, String row) {
        String keyword = ExcelReader.getCellValue(Integer.parseInt(column), Integer.parseInt(row));
        homePage.enterSearchKeywordAgain(keyword);
    }
}