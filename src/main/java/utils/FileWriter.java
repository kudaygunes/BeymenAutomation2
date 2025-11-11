package utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class FileWriter {
    private static final Logger logger = LogManager.getLogger(FileWriter.class);
    private static final String OUTPUT_DIR = "test-output";
    private static final String FILE_NAME = "product_info.txt";
    private static final String FILE_PATH = OUTPUT_DIR + File.separator + FILE_NAME;

    /**
     * Ürün bilgilerini txt dosyasına yazar
     * @param productName Ürün adı
     * @param productPrice Ürün fiyatı
     */
    public static void writeProductInfo(String productName, String productPrice) {
        logger.info("Ürün bilgileri dosyaya yazılıyor...");

        try {
            // Klasör yoksa oluştur
            File directory = new File(OUTPUT_DIR);
            if (!directory.exists()) {
                directory.mkdirs();
                logger.info("Output klasörü oluşturuldu: " + OUTPUT_DIR);
            }

            // Dosyayı oluştur veya üzerine yaz
            try (BufferedWriter writer = Files.newBufferedWriter(
                    Paths.get(FILE_PATH),
                    StandardOpenOption.CREATE,
                    StandardOpenOption.TRUNCATE_EXISTING)) {

                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
                String timestamp = LocalDateTime.now().format(formatter);

                writer.write("=".repeat(50));
                writer.newLine();
                writer.write("ÜRÜN BİLGİLERİ");
                writer.newLine();
                writer.write("=".repeat(50));
                writer.newLine();
                writer.write("Tarih/Saat: " + timestamp);
                writer.newLine();
                writer.newLine();
                writer.write("Ürün Adı: " + productName);
                writer.newLine();
                writer.write("Ürün Fiyatı: " + productPrice);
                writer.newLine();
                writer.write("=".repeat(50));

                logger.info("Ürün bilgileri başarıyla yazıldı: " + FILE_PATH);
                logger.info("Ürün: " + productName + " - Fiyat: " + productPrice);
            }

        } catch (IOException e) {
            logger.error("Dosya yazma hatası: " + e.getMessage(), e);
            throw new RuntimeException("Dosya yazılamadı: " + e.getMessage(), e);
        }
    }

    /**
     * Dosya yolunu döndürür
     * @return Dosya yolu
     */
    public static String getFilePath() {
        return FILE_PATH;
    }
}