package ecommerce.v4_polymorphism;

import java.math.BigDecimal;

/**
 * Rabat procentowy (np. "PERCENT10" = 10% rabatu)
 */
public class PercentageDiscount implements DiscountStrategy {

    private final int percentage;

    public PercentageDiscount(int percentage) {
        this.percentage = percentage;
    }

    @Override
    public BigDecimal calculate(DiscountContext context) {
        return context.getSubtotal()
                .multiply(new BigDecimal(percentage))
                .divide(new BigDecimal("100"));
    }

    @Override
    public boolean isApplicable(DiscountContext context) {
        return true;
    }

    @Override
    public String getDescription() {
        return percentage + "% rabatu";
    }
}

