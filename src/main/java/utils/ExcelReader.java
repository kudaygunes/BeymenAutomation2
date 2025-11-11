package utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;

public class ExcelReader {
    private static final Logger logger = LogManager.getLogger(ExcelReader.class);
    private static final String EXCEL_PATH = "src/test/resources/testdata/search_keywords.xlsx";

    /**
     * Excel dosyasından belirtilen kolon ve satırdaki değeri okur
     * @param column Kolon numarası (1'den başlar)
     * @param row Satır numarası (1'den başlar)
     * @return Hücredeki değer
     */
    public static String getCellValue(int column, int row) {
        logger.info("Excel dosyasından veri okunuyor: Kolon=" + column + ", Satır=" + row);

        try (FileInputStream fis = new FileInputStream(EXCEL_PATH);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheetAt(0);
            Row excelRow = sheet.getRow(row - 1); // Excel 1'den başlar, POI 0'dan

            if (excelRow == null) {
                logger.error("Satır bulunamadı: " + row);
                throw new RuntimeException("Satır " + row + " bulunamadı");
            }

            Cell cell = excelRow.getCell(column - 1); // Excel 1'den başlar, POI 0'dan

            if (cell == null) {
                logger.error("Hücre bulunamadı: Kolon=" + column + ", Satır=" + row);
                throw new RuntimeException("Hücre bulunamadı");
            }

            String value = cell.getStringCellValue();
            logger.info("Okunan değer: " + value);
            return value;

        } catch (IOException e) {
            logger.error("Excel dosyası okuma hatası: " + e.getMessage(), e);
            throw new RuntimeException("Excel dosyası okunamadı: " + e.getMessage(), e);
        }
    }
}