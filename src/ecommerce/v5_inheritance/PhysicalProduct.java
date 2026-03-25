package ecommerce.v5_inheritance;

import java.math.BigDecimal;

/**
 * Produkt fizyczny - wymaga dostawy
 */
public class PhysicalProduct extends Product {

    private final BigDecimal weight; // w kg
    private final BigDecimal width;  // wymiary do obliczenia kosztów dostawy
    private final BigDecimal height;
    private final BigDecimal depth;
    private final int stockQuantity;

    public PhysicalProduct(Long id, String name, String description, BigDecimal price,
                           BigDecimal weight, BigDecimal width, BigDecimal height,
                           BigDecimal depth, int stockQuantity) {
        super(id, name, description, price);
        this.weight = weight;
        this.width = width;
        this.height = height;
        this.depth = depth;
        this.stockQuantity = stockQuantity;
    }

    @Override
    public boolean requiresShipping() {
        return true;
    }

    @Override
    public BigDecimal getWeight() {
        return weight;
    }

    @Override
    public String getTypeName() {
        return "Produkt fizyczny";
    }

    @Override
    public boolean hasExpirationDate() {
        return false;
    }

    // Metody specyficzne dla produktów fizycznych

    public boolean isInStock() {
        return stockQuantity > 0;
    }

    public BigDecimal calculateVolume() {
        return width.multiply(height).multiply(depth);
    }

    public BigDecimal getWidth() { return width; }
    public BigDecimal getHeight() { return height; }
    public BigDecimal getDepth() { return depth; }
    public int getStockQuantity() { return stockQuantity; }
}

