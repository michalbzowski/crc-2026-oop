package ecommerce.v5_inheritance;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Klient premium - klient z subskrypcją premium
 */
public class PremiumCustomer extends Customer {

    private static final BigDecimal DISCOUNT_RATE = new BigDecimal("0.05"); // 5%

    public PremiumCustomer(Long id, String email, String phoneNumber, String country,
                           String creditCardToken, BigDecimal credit, int loyaltyPoints) {
        super(id, email, phoneNumber, country, creditCardToken, credit, loyaltyPoints);
    }

    @Override
    public BigDecimal calculateDiscount(BigDecimal subtotal) {
        // 5% rabatu dla klientów premium
        return subtotal.multiply(DISCOUNT_RATE);
    }

    @Override
    public int calculateLoyaltyPoints(BigDecimal totalAmount) {
        // 1 punkt za każde 5 zł (2x więcej niż regular)
        return totalAmount.divide(new BigDecimal("5"), RoundingMode.DOWN).intValue();
    }

    @Override
    public String getTypeName() {
        return "Klient premium";
    }

    @Override
    public boolean hasFreeStandardDelivery() {
        return false; // Premium nie ma darmowej dostawy automatycznie
    }
}

