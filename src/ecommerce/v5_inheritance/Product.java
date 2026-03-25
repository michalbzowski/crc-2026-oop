package ecommerce.v5_inheritance;

import java.math.BigDecimal;

/**
 * Abstrakcyjna klasa bazowa dla produktów
 */
public abstract class Product {
    protected final Long id;
    protected final String name;
    protected final String description;
    protected final BigDecimal price;

    protected Product(Long id, String name, String description, BigDecimal price) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
    }

    // Metody abstrakcyjne

    /**
     * Czy produkt wymaga fizycznej dostawy?
     */
    public abstract boolean requiresShipping();

    /**
     * Waga produktu (0 dla produktów cyfrowych)
     */
    public abstract BigDecimal getWeight();

    /**
     * Nazwa typu produktu
     */
    public abstract String getTypeName();

    /**
     * Czy produkt ma ograniczony czas dostępu? (np. subskrypcja)
     */
    public abstract boolean hasExpirationDate();

    // Metody wspólne

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public BigDecimal getPrice() { return price; }
}

