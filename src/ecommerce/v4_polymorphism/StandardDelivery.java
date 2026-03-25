package ecommerce.v4_polymorphism;

import java.math.BigDecimal;

/**
 * Dostawa standardowa (kurier)
 */
public class StandardDelivery implements DeliveryMethod {

    private static final BigDecimal BASE_COST = new BigDecimal("10.00");
    private static final BigDecimal COST_PER_KG = new BigDecimal("0.50");
    private static final BigDecimal FREE_DELIVERY_THRESHOLD = new BigDecimal("200.00");

    @Override
    public BigDecimal calculateCost(DeliveryContext context) {
        // Darmowa dostawa dla VIP lub dużych zamówień
        if (isEligibleForFreeDelivery(context)) {
            return BigDecimal.ZERO;
        }

        return BASE_COST.add(context.getTotalWeight().multiply(COST_PER_KG));
    }

    private boolean isEligibleForFreeDelivery(DeliveryContext context) {
        return context.getCustomer().isVip() ||
               context.getOrderValue().compareTo(FREE_DELIVERY_THRESHOLD) > 0;
    }

    @Override
    public int getEstimatedDays() {
        return 5;
    }

    @Override
    public boolean requiresShipping() {
        return true;
    }

    @Override
    public boolean isAvailableFor(DeliveryContext context) {
        return context.getShippingAddress() != null;
    }

    @Override
    public String getDisplayName() {
        return "Dostawa standardowa (5 dni)";
    }
}

