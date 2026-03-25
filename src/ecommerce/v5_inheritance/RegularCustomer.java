package ecommerce.v5_inheritance;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Klient regularny - podstawowy typ klienta
 */
public class RegularCustomer extends Customer {

    public RegularCustomer(Long id, String email, String phoneNumber, String country,
                           String creditCardToken, BigDecimal credit, int loyaltyPoints) {
        super(id, email, phoneNumber, country, creditCardToken, credit, loyaltyPoints);
    }

    @Override
    public BigDecimal calculateDiscount(BigDecimal subtotal) {
        // Klient regularny nie ma rabatu za typ klienta
        return BigDecimal.ZERO;
    }

    @Override
    public int calculateLoyaltyPoints(BigDecimal totalAmount) {
        // 1 punkt za każde 10 zł
        return totalAmount.divide(new BigDecimal("10"), RoundingMode.DOWN).intValue();
    }

    @Override
    public String getTypeName() {
        return "Klient regularny";
    }

    @Override
    public boolean hasFreeStandardDelivery() {
        return false;
    }
}

