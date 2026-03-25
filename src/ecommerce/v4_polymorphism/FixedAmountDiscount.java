package ecommerce.v4_polymorphism;

import java.math.BigDecimal;

/**
 * Rabat kwotowy (np. "FIXED50" = 50 zł rabatu)
 */
public class FixedAmountDiscount implements DiscountStrategy {

    private final BigDecimal amount;

    public FixedAmountDiscount(BigDecimal amount) {
        this.amount = amount;
    }

    @Override
    public BigDecimal calculate(DiscountContext context) {
        // Rabat nie może być większy niż wartość zamówienia
        return amount.min(context.getSubtotal());
    }

    @Override
    public boolean isApplicable(DiscountContext context) {
        return context.getSubtotal().compareTo(amount) >= 0;
    }

    @Override
    public String getDescription() {
        return amount + " zł rabatu";
    }
}

