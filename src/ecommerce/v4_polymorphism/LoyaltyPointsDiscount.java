package ecommerce.v4_polymorphism;

import java.math.BigDecimal;

/**
 * Rabat za punkty lojalnościowe
 */
public class LoyaltyPointsDiscount implements DiscountStrategy {

    private static final BigDecimal POINTS_VALUE = new BigDecimal("0.10"); // 1 punkt = 0.10 zł

    @Override
    public BigDecimal calculate(DiscountContext context) {
        int points = context.getCustomer().getLoyaltyPoints();
        BigDecimal discount = new BigDecimal(points).multiply(POINTS_VALUE);
        // Rabat nie może być większy niż wartość zamówienia
        return discount.min(context.getSubtotal());
    }

    @Override
    public boolean isApplicable(DiscountContext context) {
        return context.getCustomer().getLoyaltyPoints() > 0;
    }

    @Override
    public String getDescription() {
        return "Rabat za punkty lojalnościowe";
    }
}

