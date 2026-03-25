package ecommerce.v4_polymorphism;

import java.math.BigDecimal;

/**
 * Dostawa ekspresowa (kurier następnego dnia)
 */
public class ExpressDelivery implements DeliveryMethod {

    private static final BigDecimal BASE_COST = new BigDecimal("25.00");
    private static final BigDecimal COST_PER_KG = new BigDecimal("1.00");

    @Override
    public BigDecimal calculateCost(DeliveryContext context) {
        // Dostawa ekspresowa nigdy nie jest darmowa
        return BASE_COST.add(context.getTotalWeight().multiply(COST_PER_KG));
    }

    @Override
    public int getEstimatedDays() {
        return 2;
    }

    @Override
    public boolean requiresShipping() {
        return true;
    }

    @Override
    public boolean isAvailableFor(DeliveryContext context) {
        // Dostawa ekspresowa tylko w Polsce
        return context.getShippingAddress() != null &&
               context.getShippingAddress().isInPoland();
    }

    @Override
    public String getDisplayName() {
        return "Dostawa ekspresowa (2 dni)";
    }
}

