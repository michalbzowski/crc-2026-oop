package ecommerce.v4_polymorphism;

import java.math.BigDecimal;

/**
 * Dostawa cyfrowa (dla produktów cyfrowych)
 */
public class DigitalDelivery implements DeliveryMethod {

    @Override
    public BigDecimal calculateCost(DeliveryContext context) {
        // Produkty cyfrowe - brak kosztów dostawy
        return BigDecimal.ZERO;
    }

    @Override
    public int getEstimatedDays() {
        return 0; // Natychmiastowa dostawa
    }

    @Override
    public boolean requiresShipping() {
        return false;
    }

    @Override
    public boolean isAvailableFor(DeliveryContext context) {
        // Dostępna gdy waga = 0 (tylko produkty cyfrowe)
        return context.getTotalWeight().compareTo(BigDecimal.ZERO) == 0;
    }

    @Override
    public String getDisplayName() {
        return "Dostawa cyfrowa (natychmiast)";
    }
}

