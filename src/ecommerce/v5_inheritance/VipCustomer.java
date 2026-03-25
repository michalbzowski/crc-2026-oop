package ecommerce.v5_inheritance;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Klient VIP - najwyższy poziom klienta
 */
public class VipCustomer extends Customer {

    private static final BigDecimal DISCOUNT_RATE = new BigDecimal("0.10"); // 10%

    private final String personalManagerName;
    private final String personalManagerPhone;

    public VipCustomer(Long id, String email, String phoneNumber, String country,
                       String creditCardToken, BigDecimal credit, int loyaltyPoints,
                       String personalManagerName, String personalManagerPhone) {
        super(id, email, phoneNumber, country, creditCardToken, credit, loyaltyPoints);
        this.personalManagerName = personalManagerName;
        this.personalManagerPhone = personalManagerPhone;
    }

    @Override
    public BigDecimal calculateDiscount(BigDecimal subtotal) {
        // 10% rabatu dla klientów VIP
        return subtotal.multiply(DISCOUNT_RATE);
    }

    @Override
    public int calculateLoyaltyPoints(BigDecimal totalAmount) {
        // 1 punkt za każde 3 zł (3x więcej niż regular)
        return totalAmount.divide(new BigDecimal("3"), RoundingMode.DOWN).intValue();
    }

    @Override
    public String getTypeName() {
        return "Klient VIP";
    }

    @Override
    public boolean hasFreeStandardDelivery() {
        return true; // VIP zawsze ma darmową standardową dostawę
    }

    // Metody specyficzne dla VIP

    public String getPersonalManagerName() {
        return personalManagerName;
    }

    public String getPersonalManagerPhone() {
        return personalManagerPhone;
    }
}

