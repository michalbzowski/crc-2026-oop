package ecommerce.v5_inheritance;

import java.math.BigDecimal;

/**
 * Produkt cyfrowy - e-book, muzyka, oprogramowanie
 */
public class DigitalProduct extends Product {

    private final String downloadUrl;
    private final long fileSizeBytes;
    private final String fileFormat; // PDF, MP3, ZIP, etc.
    private final int maxDownloads; // limit pobrań

    public DigitalProduct(Long id, String name, String description, BigDecimal price,
                          String downloadUrl, long fileSizeBytes, String fileFormat,
                          int maxDownloads) {
        super(id, name, description, price);
        this.downloadUrl = downloadUrl;
        this.fileSizeBytes = fileSizeBytes;
        this.fileFormat = fileFormat;
        this.maxDownloads = maxDownloads;
    }

    @Override
    public boolean requiresShipping() {
        return false; // Produkty cyfrowe nie wymagają dostawy
    }

    @Override
    public BigDecimal getWeight() {
        return BigDecimal.ZERO; // Produkty cyfrowe nie mają wagi
    }

    @Override
    public String getTypeName() {
        return "Produkt cyfrowy";
    }

    @Override
    public boolean hasExpirationDate() {
        return false; // Standardowy produkt cyfrowy nie wygasa
    }

    // Metody specyficzne dla produktów cyfrowych

    public String generateDownloadLink(Long orderId) {
        return downloadUrl + "?order=" + orderId + "&token=" + generateSecureToken();
    }

    private String generateSecureToken() {
        return Long.toHexString(System.currentTimeMillis());
    }

    public String getFormattedFileSize() {
        if (fileSizeBytes < 1024) {
            return fileSizeBytes + " B";
        } else if (fileSizeBytes < 1024 * 1024) {
            return (fileSizeBytes / 1024) + " KB";
        } else {
            return (fileSizeBytes / (1024 * 1024)) + " MB";
        }
    }

    public String getDownloadUrl() { return downloadUrl; }
    public long getFileSizeBytes() { return fileSizeBytes; }
    public String getFileFormat() { return fileFormat; }
    public int getMaxDownloads() { return maxDownloads; }
}

