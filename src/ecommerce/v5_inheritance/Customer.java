package ecommerce.v5_inheritance;

import java.math.BigDecimal;

/**
 * WERSJA 5: Dziedziczenie
 *
 * Pokazuje użycie dziedziczenia dla:
 * - Typów klientów (RegularCustomer, PremiumCustomer, VipCustomer)
 * - Typów produktów (PhysicalProduct, DigitalProduct, SubscriptionProduct)
 *
 * Zalety:
 * - Wspólna logika w klasie bazowej
 * - Specyficzne zachowania w klasach pochodnych
 * - Można łączyć z polimorfizmem (klasy implementują interfejsy)
 *
 * Wady:
 * - Sztywna hierarchia - trudno zmienić typ w runtime
 * - Problem z wielokrotnym dziedziczeniem
 * - Lepiej preferować kompozycję nad dziedziczenie
 */

// ==================== HIERARCHIA KLIENTÓW ====================

/**
 * Abstrakcyjna klasa bazowa dla klientów
 */
public abstract class Customer {
    protected final Long id;
    protected final String email;
    protected final String phoneNumber;
    protected final String country;
    protected final String creditCardToken;
    protected BigDecimal credit;
    protected int loyaltyPoints;

    protected Customer(Long id, String email, String phoneNumber, String country,
                       String creditCardToken, BigDecimal credit, int loyaltyPoints) {
        this.id = id;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.country = country;
        this.creditCardToken = creditCardToken;
        this.credit = credit;
        this.loyaltyPoints = loyaltyPoints;
    }

    // Metody abstrakcyjne - każdy typ klienta implementuje po swojemu

    /**
     * Oblicza rabat dla danego typu klienta
     */
    public abstract BigDecimal calculateDiscount(BigDecimal subtotal);

    /**
     * Oblicza punkty lojalnościowe dla danego typu klienta
     */
    public abstract int calculateLoyaltyPoints(BigDecimal totalAmount);

    /**
     * Zwraca nazwę typu klienta
     */
    public abstract String getTypeName();

    /**
     * Sprawdza czy klient ma darmową dostawę
     */
    public abstract boolean hasFreeStandardDelivery();

    // Metody wspólne dla wszystkich klientów

    public boolean hasCreditCard() {
        return creditCardToken != null && !creditCardToken.isEmpty();
    }

    public boolean hasEmail() {
        return email != null && !email.isEmpty();
    }

    public boolean hasPhoneNumber() {
        return phoneNumber != null && !phoneNumber.isEmpty();
    }

    public boolean isFromPoland() {
        return "PL".equals(country);
    }

    public void deductCredit(BigDecimal amount) {
        this.credit = this.credit.subtract(amount);
    }

    public void addLoyaltyPoints(int points) {
        this.loyaltyPoints += points;
    }

    // Gettery
    public Long getId() { return id; }
    public String getEmail() { return email; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getCountry() { return country; }
    public String getCreditCardToken() { return creditCardToken; }
    public BigDecimal getCredit() { return credit; }
    public int getLoyaltyPoints() { return loyaltyPoints; }
}

