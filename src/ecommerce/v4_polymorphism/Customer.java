package ecommerce.v4_polymorphism;

import java.math.BigDecimal;

/**
 * Klasa Customer dla wersji z polimorfizmem
 */
public class Customer {
    private final Long id;
    private final String email;
    private final String phoneNumber;
    private final String country;
    private final String creditCardToken;
    private BigDecimal credit;
    private int loyaltyPoints;
    private final CustomerType type;

    public Customer(Long id, String email, String phoneNumber, String country,
                    String creditCardToken, BigDecimal credit, int loyaltyPoints,
                    CustomerType type) {
        this.id = id;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.country = country;
        this.creditCardToken = creditCardToken;
        this.credit = credit;
        this.loyaltyPoints = loyaltyPoints;
        this.type = type;
    }

    // Metody sprawdzające dostępność metod płatności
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

    public boolean isVip() {
        return type == CustomerType.VIP;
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
    public CustomerType getType() { return type; }
}

