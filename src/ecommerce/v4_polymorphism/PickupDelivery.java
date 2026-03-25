package ecommerce.v4_polymorphism;

import java.math.BigDecimal;

/**
 * Odbiór osobisty w punkcie
 */
public class PickupDelivery implements DeliveryMethod {

    private final String pickupPointId;
    private final String pickupPointName;

    public PickupDelivery(String pickupPointId, String pickupPointName) {
        this.pickupPointId = pickupPointId;
        this.pickupPointName = pickupPointName;
    }

    @Override
    public BigDecimal calculateCost(DeliveryContext context) {
        // Odbiór osobisty jest zawsze darmowy
        return BigDecimal.ZERO;
    }

    @Override
    public int getEstimatedDays() {
        return 1;
    }

    @Override
    public boolean requiresShipping() {
        return false; // Klient sam odbiera
    }

    @Override
    public boolean isAvailableFor(DeliveryContext context) {
        return true; // Zawsze dostępny
    }

    @Override
    public String getDisplayName() {
        return "Odbiór osobisty: " + pickupPointName;
    }

    public String getPickupPointId() {
        return pickupPointId;
    }
}

