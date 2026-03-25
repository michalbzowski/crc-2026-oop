package ecommerce.v4_polymorphism;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Typ klienta jako enum (przygotowanie do dziedziczenia w v5)
 */
public enum CustomerType {
    REGULAR {
        @Override
        public BigDecimal calculateDiscount(BigDecimal subtotal) {
            return BigDecimal.ZERO;
        }

        @Override
        public int calculateLoyaltyPoints(BigDecimal totalAmount) {
            return totalAmount.divide(new BigDecimal("10"), RoundingMode.DOWN).intValue();
        }
    },
    PREMIUM {
        @Override
        public BigDecimal calculateDiscount(BigDecimal subtotal) {
            return subtotal.multiply(new BigDecimal("0.05")); // 5% rabatu
        }

        @Override
        public int calculateLoyaltyPoints(BigDecimal totalAmount) {
            return totalAmount.divide(new BigDecimal("5"), RoundingMode.DOWN).intValue();
        }
    },
    VIP {
        @Override
        public BigDecimal calculateDiscount(BigDecimal subtotal) {
            return subtotal.multiply(new BigDecimal("0.10")); // 10% rabatu
        }

        @Override
        public int calculateLoyaltyPoints(BigDecimal totalAmount) {
            return totalAmount.divide(new BigDecimal("3"), RoundingMode.DOWN).intValue();
        }
    };

    public abstract BigDecimal calculateDiscount(BigDecimal subtotal);
    public abstract int calculateLoyaltyPoints(BigDecimal totalAmount);
}

